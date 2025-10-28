-- ========================================
-- Note-Taking Application Database Setup
-- ========================================

-- Create database
CREATE DATABASE IF NOT EXISTS notesdb;
USE notesdb;

-- Drop existing tables if they exist (for clean setup)
DROP TABLE IF EXISTS notes;
DROP TABLE IF EXISTS users;

-- ========================================
-- Create Users Table
-- ========================================
CREATE TABLE users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    contact VARCHAR(20),
    join_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ========================================
-- Create Notes Table
-- ========================================
CREATE TABLE notes (
    note_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    category VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_category (category),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ========================================
-- Insert Sample Data (Optional)
-- ========================================

-- Sample Users
INSERT INTO users (name, email, contact) VALUES
('John Doe', 'john.doe@example.com', '1234567890'),
('Jane Smith', 'jane.smith@example.com', '0987654321'),
('Bob Johnson', 'bob.johnson@example.com', '5555555555');

-- Sample Notes
INSERT INTO notes (user_id, title, content, category) VALUES
(1, 'Meeting Notes', 'Discussed project timeline and deliverables for Q1 2024. Key points: \n- Launch date: March 15\n- Team size: 5 members\n- Budget approved', 'Work'),
(1, 'Shopping List', 'Groceries needed:\n- Milk\n- Bread\n- Eggs\n- Fruits\n- Vegetables', 'Personal'),
(1, 'Book Ideas', 'Ideas for my next novel:\n- Mystery thriller set in Tokyo\n- Character: Detective with photographic memory\n- Plot twist: The victim is still alive', 'Ideas'),
(2, 'Workout Plan', 'Monday: Chest and Triceps\nTuesday: Back and Biceps\nWednesday: Legs\nThursday: Shoulders\nFriday: Cardio', 'Health'),
(2, 'Travel Plans', 'Summer vacation to Europe:\n- Paris (3 days)\n- Rome (4 days)\n- Barcelona (3 days)\nTotal budget: $3000', 'Travel'),
(3, 'Project Ideas', 'New app concepts:\n1. AI-powered recipe generator\n2. Fitness tracker with social features\n3. Language learning gamification', 'Work');

-- ========================================
-- Verify Data
-- ========================================
SELECT 'Users Table' as 'Table', COUNT(*) as 'Row Count' FROM users
UNION ALL
SELECT 'Notes Table', COUNT(*) FROM notes;

-- Display sample data
SELECT u.name as 'User', COUNT(n.note_id) as 'Number of Notes'
FROM users u
LEFT JOIN notes n ON u.user_id = n.user_id
GROUP BY u.user_id, u.name;

-- ========================================
-- Useful Queries
-- ========================================

-- Get all notes with user information
-- SELECT n.note_id, n.title, n.category, n.created_at, u.name as user_name
-- FROM notes n
-- JOIN users u ON n.user_id = u.user_id
-- ORDER BY n.created_at DESC;

-- Get notes by category
-- SELECT * FROM notes WHERE category = 'Work';

-- Search notes by title or content
-- SELECT * FROM notes WHERE title LIKE '%meeting%' OR content LIKE '%meeting%';

-- Get recent notes (last 7 days)
-- SELECT * FROM notes WHERE created_at >= DATE_SUB(NOW(), INTERVAL 7 DAY);

-- ========================================
-- Database Setup Complete!
-- ========================================

