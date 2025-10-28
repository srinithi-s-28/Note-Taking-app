// API Base URL
const API_BASE_URL = 'http://localhost:8080/api';

let currentNoteId = null;
let isAdmin = false;

// Load data on page load
document.addEventListener('DOMContentLoaded', function() {
    checkUserRole();
    loadAllNotes();
    loadUsersForDropdown();
});

// Check if current user is admin
async function checkUserRole() {
    try {
        const response = await fetch(`${API_BASE_URL}/auth/user`);
        if (response.ok) {
            const userInfo = await response.json();
            isAdmin = userInfo.isAdmin;
            console.log('User is admin:', isAdmin);

            // Display user info in navbar
            const userInfoElement = document.getElementById('userInfo');
            if (userInfoElement) {
                userInfoElement.textContent = `👤 ${userInfo.username} ${userInfo.isAdmin ? '(Admin)' : '(User)'}`;
            }
        }
    } catch (error) {
        console.error('Error checking user role:', error);
    }
}

// Load all notes
async function loadAllNotes() {
    try {
        const response = await fetch(`${API_BASE_URL}/notes`);
        const notes = await response.json();
        displayNotes(notes);
    } catch (error) {
        console.error('Error loading notes:', error);
        showError('Failed to load notes');
    }
}

// Load users for dropdown
async function loadUsersForDropdown() {
    try {
        const response = await fetch(`${API_BASE_URL}/users`);
        const users = await response.json();
        
        // Populate note form dropdown
        const noteUserSelect = document.getElementById('noteUser');
        noteUserSelect.innerHTML = '<option value="">Select User</option>' +
            users.map(user => `<option value="${user.userId}">${escapeHtml(user.name)}</option>`).join('');
        
        // Populate filter dropdown
        const userFilterSelect = document.getElementById('userFilter');
        userFilterSelect.innerHTML = '<option value="">All Users</option>' +
            users.map(user => `<option value="${user.userId}">${escapeHtml(user.name)}</option>`).join('');
    } catch (error) {
        console.error('Error loading users:', error);
    }
}

// Display notes in grid
function displayNotes(notes) {
    const notesGrid = document.getElementById('notesGrid');

    if (notes.length === 0) {
        notesGrid.innerHTML = '<p style="text-align: center; color: #666;">No notes found. Create your first note!</p>';
        return;
    }

    notesGrid.innerHTML = notes.map(note => `
        <div class="note-card" onclick="viewNote(${note.noteId})">
            <h3>${escapeHtml(note.title)}</h3>
            ${note.category ? `<span class="note-category">${escapeHtml(note.category)}</span>` : ''}
            <div class="note-preview">${escapeHtml(note.content.substring(0, 150))}${note.content.length > 150 ? '...' : ''}</div>
            <p class="note-date">Created: ${formatDate(note.createdAt)}</p>
            ${isAdmin ? `
            <div class="note-card-actions" onclick="event.stopPropagation()">
                <button class="btn btn-primary" onclick="editNote(${note.noteId})">Edit</button>
                <button class="btn btn-danger" onclick="deleteNote(${note.noteId})">Delete</button>
            </div>
            ` : ''}
        </div>
    `).join('');
}

// Show add note modal
function showAddNoteModal() {
    document.getElementById('modalTitle').textContent = 'Create New Note';
    document.getElementById('noteForm').reset();
    document.getElementById('noteId').value = '';
    document.getElementById('noteModal').style.display = 'block';
}

// Close note modal
function closeNoteModal() {
    document.getElementById('noteModal').style.display = 'none';
}

// View note details
async function viewNote(noteId) {
    try {
        const response = await fetch(`${API_BASE_URL}/notes/${noteId}`);
        const note = await response.json();
        
        currentNoteId = noteId;
        document.getElementById('viewNoteTitle').textContent = note.title;
        document.getElementById('viewNoteCategory').textContent = note.category || 'Uncategorized';
        document.getElementById('viewNoteDate').textContent = 'Created: ' + formatDate(note.createdAt);
        document.getElementById('viewNoteContent').textContent = note.content;
        document.getElementById('viewNoteModal').style.display = 'block';
    } catch (error) {
        console.error('Error loading note:', error);
        showError('Failed to load note details');
    }
}

// Close view note modal
function closeViewNoteModal() {
    document.getElementById('viewNoteModal').style.display = 'none';
    currentNoteId = null;
}

// Edit note from view modal
function editNoteFromView() {
    closeViewNoteModal();
    editNote(currentNoteId);
}

// Delete note from view modal
function deleteNoteFromView() {
    closeViewNoteModal();
    deleteNote(currentNoteId);
}

// Edit note
async function editNote(noteId) {
    try {
        const response = await fetch(`${API_BASE_URL}/notes/${noteId}`);
        const note = await response.json();
        
        document.getElementById('modalTitle').textContent = 'Edit Note';
        document.getElementById('noteId').value = note.noteId;
        document.getElementById('noteUser').value = note.userId;
        document.getElementById('noteTitle').value = note.title;
        document.getElementById('noteCategory').value = note.category || '';
        document.getElementById('noteContent').value = note.content;
        document.getElementById('noteModal').style.display = 'block';
    } catch (error) {
        console.error('Error loading note:', error);
        showError('Failed to load note details');
    }
}

// Delete note
async function deleteNote(noteId) {
    if (!confirm('Are you sure you want to delete this note?')) {
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}/notes/${noteId}`, {
            method: 'DELETE'
        });
        
        if (response.ok) {
            showSuccess('Note deleted successfully');
            loadAllNotes();
        } else {
            const error = await response.json();
            showError(error.error || 'Failed to delete note');
        }
    } catch (error) {
        console.error('Error deleting note:', error);
        showError('Failed to delete note');
    }
}

// Search notes
async function searchNotes() {
    const keyword = document.getElementById('searchInput').value.trim();
    
    if (!keyword) {
        loadAllNotes();
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}/notes/search?keyword=${encodeURIComponent(keyword)}`);
        const notes = await response.json();
        displayNotes(notes);
    } catch (error) {
        console.error('Error searching notes:', error);
        showError('Failed to search notes');
    }
}

// Filter by user
async function filterByUser() {
    const userId = document.getElementById('userFilter').value;
    
    if (!userId) {
        loadAllNotes();
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}/notes?userId=${userId}`);
        const notes = await response.json();
        displayNotes(notes);
    } catch (error) {
        console.error('Error filtering notes:', error);
        showError('Failed to filter notes');
    }
}

// Handle form submission
document.getElementById('noteForm').addEventListener('submit', async function(e) {
    e.preventDefault();
    
    const noteId = document.getElementById('noteId').value;
    const userId = document.getElementById('noteUser').value;
    const noteData = {
        title: document.getElementById('noteTitle').value,
        category: document.getElementById('noteCategory').value,
        content: document.getElementById('noteContent').value
    };
    
    if (!userId && !noteId) {
        showError('Please select a user');
        return;
    }
    
    try {
        let response;
        if (noteId) {
            // Update existing note
            response = await fetch(`${API_BASE_URL}/notes/${noteId}`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(noteData)
            });
        } else {
            // Create new note
            response = await fetch(`${API_BASE_URL}/notes?userId=${userId}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(noteData)
            });
        }
        
        if (response.ok) {
            showSuccess(noteId ? 'Note updated successfully' : 'Note created successfully');
            closeNoteModal();
            loadAllNotes();
        } else {
            const error = await response.json();
            showError(error.error || 'Failed to save note');
        }
    } catch (error) {
        console.error('Error saving note:', error);
        showError('Failed to save note');
    }
});

// Close modals when clicking outside
window.onclick = function(event) {
    const noteModal = document.getElementById('noteModal');
    const viewNoteModal = document.getElementById('viewNoteModal');
    
    if (event.target === noteModal) {
        closeNoteModal();
    }
    if (event.target === viewNoteModal) {
        closeViewNoteModal();
    }
}

// Allow search on Enter key
document.getElementById('searchInput').addEventListener('keypress', function(e) {
    if (e.key === 'Enter') {
        searchNotes();
    }
});

// Utility functions
function formatDate(dateString) {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', { 
        year: 'numeric', 
        month: 'short', 
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    });
}

function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

function showSuccess(message) {
    alert(message);
}

function showError(message) {
    alert('Error: ' + message);
}

