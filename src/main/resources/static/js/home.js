// API Base URL
const API_BASE_URL = 'http://localhost:8080/api';

// Load statistics on page load
document.addEventListener('DOMContentLoaded', function() {
    loadStatistics();
});

// Load statistics
async function loadStatistics() {
    try {
        // Load total users
        const usersResponse = await fetch(`${API_BASE_URL}/users`);
        const users = await usersResponse.json();
        document.getElementById('totalUsers').textContent = users.length;
        
        // Load total notes
        const notesResponse = await fetch(`${API_BASE_URL}/notes`);
        const notes = await notesResponse.json();
        document.getElementById('totalNotes').textContent = notes.length;
        
        // Load recent notes (last 7 days)
        const recentResponse = await fetch(`${API_BASE_URL}/reports/notes-after?days=7`);
        const recentNotes = await recentResponse.json();
        document.getElementById('recentNotes').textContent = recentNotes.length;
        
    } catch (error) {
        console.error('Error loading statistics:', error);
        // Set default values on error
        document.getElementById('totalUsers').textContent = '0';
        document.getElementById('totalNotes').textContent = '0';
        document.getElementById('recentNotes').textContent = '0';
    }
}

