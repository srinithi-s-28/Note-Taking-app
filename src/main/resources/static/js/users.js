// API Base URL
const API_BASE_URL = 'http://localhost:8080/api';

// Load users on page load
document.addEventListener('DOMContentLoaded', function() {
    loadUsers();
});

// Load all users
async function loadUsers() {
    try {
        const response = await fetch(`${API_BASE_URL}/users`);
        const users = await response.json();
        displayUsers(users);
    } catch (error) {
        console.error('Error loading users:', error);
        showError('Failed to load users');
    }
}

// Display users in grid
function displayUsers(users) {
    const usersGrid = document.getElementById('usersGrid');
    
    if (users.length === 0) {
        usersGrid.innerHTML = '<p style="text-align: center; color: #666;">No users found. Create your first user!</p>';
        return;
    }
    
    usersGrid.innerHTML = users.map(user => `
        <div class="user-card">
            <h3>${escapeHtml(user.name)}</h3>
            <p><strong>Email:</strong> ${escapeHtml(user.email)}</p>
            <p><strong>Contact:</strong> ${user.contact ? escapeHtml(user.contact) : 'N/A'}</p>
            <p><strong>Joined:</strong> ${formatDate(user.joinDate)}</p>
            <p><strong>Notes:</strong> ${user.notes ? user.notes.length : 0}</p>
            <div class="user-card-actions">
                <button class="btn btn-primary" onclick="editUser(${user.userId})">Edit</button>
                <button class="btn btn-danger" onclick="deleteUser(${user.userId})">Delete</button>
            </div>
        </div>
    `).join('');
}

// Show add user modal
function showAddUserModal() {
    document.getElementById('modalTitle').textContent = 'Add New User';
    document.getElementById('userForm').reset();
    document.getElementById('userId').value = '';
    document.getElementById('userModal').style.display = 'block';
}

// Close user modal
function closeUserModal() {
    document.getElementById('userModal').style.display = 'none';
}

// Edit user
async function editUser(userId) {
    try {
        const response = await fetch(`${API_BASE_URL}/users/${userId}`);
        const user = await response.json();
        
        document.getElementById('modalTitle').textContent = 'Edit User';
        document.getElementById('userId').value = user.userId;
        document.getElementById('userName').value = user.name;
        document.getElementById('userEmail').value = user.email;
        document.getElementById('userContact').value = user.contact || '';
        document.getElementById('userModal').style.display = 'block';
    } catch (error) {
        console.error('Error loading user:', error);
        showError('Failed to load user details');
    }
}

// Delete user
async function deleteUser(userId) {
    if (!confirm('Are you sure you want to delete this user? All associated notes will also be deleted.')) {
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}/users/${userId}`, {
            method: 'DELETE'
        });
        
        if (response.ok) {
            showSuccess('User deleted successfully');
            loadUsers();
        } else {
            const error = await response.json();
            showError(error.error || 'Failed to delete user');
        }
    } catch (error) {
        console.error('Error deleting user:', error);
        showError('Failed to delete user');
    }
}

// Handle form submission
document.getElementById('userForm').addEventListener('submit', async function(e) {
    e.preventDefault();
    
    const userId = document.getElementById('userId').value;
    const userData = {
        name: document.getElementById('userName').value,
        email: document.getElementById('userEmail').value,
        contact: document.getElementById('userContact').value
    };
    
    try {
        let response;
        if (userId) {
            // Update existing user
            response = await fetch(`${API_BASE_URL}/users/${userId}`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(userData)
            });
        } else {
            // Create new user
            response = await fetch(`${API_BASE_URL}/users`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(userData)
            });
        }
        
        if (response.ok) {
            showSuccess(userId ? 'User updated successfully' : 'User created successfully');
            closeUserModal();
            loadUsers();
        } else {
            const error = await response.json();
            showError(error.error || 'Failed to save user');
        }
    } catch (error) {
        console.error('Error saving user:', error);
        showError('Failed to save user');
    }
});

// Close modal when clicking outside
window.onclick = function(event) {
    const modal = document.getElementById('userModal');
    if (event.target === modal) {
        closeUserModal();
    }
}

// Utility functions
function formatDate(dateString) {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', { year: 'numeric', month: 'short', day: 'numeric' });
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

