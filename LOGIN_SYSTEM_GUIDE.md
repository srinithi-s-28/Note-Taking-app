# 🔐 Login System & Admin Access Guide

## Overview
The Note-Taking Application now includes a secure login system with role-based access control. Only **ADMIN** users can edit or delete notes, while regular users can only view notes.

---

## 🎯 Features Implemented

### 1. **Spring Security Integration**
- ✅ Secure authentication using Spring Security
- ✅ Password encryption with BCrypt
- ✅ Session-based authentication
- ✅ Role-based access control (RBAC)

### 2. **User Roles**
- **ROLE_ADMIN**: Can view, create, edit, and delete notes
- **ROLE_USER**: Can only view notes (no edit/delete buttons shown)

### 3. **Login Page**
- Beautiful, modern login interface
- Error messages for invalid credentials
- Success message on logout
- Demo credentials displayed on the page

---

## 🔑 Default User Credentials

### Admin Account
- **Username**: `admin`
- **Password**: `admin123`
- **Permissions**: Full access (view, create, edit, delete notes)

### Regular User Account
- **Username**: `user`
- **Password**: `user123`
- **Permissions**: View-only access (cannot edit or delete notes)

---

## 🚀 How to Use

### 1. **Start the Application**
```bash
mvn spring-boot:run
```

### 2. **Access the Application**
- Open your browser and go to: `http://localhost:8080`
- You will be automatically redirected to the login page

### 3. **Login**
- Enter username and password
- Click "Sign In"
- You'll be redirected to the home page

### 4. **Test Admin Features**
- Login as **admin** (admin / admin123)
- Go to the Notes page
- You will see **Edit** and **Delete** buttons on each note
- You can modify and delete any note

### 5. **Test User Features**
- Logout (click Logout in the navigation)
- Login as **user** (user / user123)
- Go to the Notes page
- You will **NOT** see Edit or Delete buttons
- You can only view notes

---

## 🛡️ Security Features

### Protected Endpoints
- `/api/notes/**` - Requires authentication
- `/api/users/**` - Requires ADMIN role
- `PUT /api/notes/{id}` - Requires ADMIN role
- `DELETE /api/notes/{id}` - Requires ADMIN role

### Public Endpoints
- `/login` - Login page
- `/css/**` - Static CSS files
- `/js/**` - Static JavaScript files

### Password Security
- All passwords are encrypted using BCrypt
- Passwords are never stored in plain text
- Strong password hashing algorithm (cost factor: 10)

---

## 📁 Files Created/Modified

### New Files
1. **AppUser.java** - User entity with username, password, and role
2. **AppUserRepository.java** - JPA repository for user data
3. **CustomUserDetailsService.java** - Spring Security user details service
4. **SecurityConfig.java** - Spring Security configuration
5. **AuthController.java** - REST endpoint to get current user info
6. **DataInitializer.java** - Creates default admin and user accounts
7. **login.html** - Beautiful login page

### Modified Files
1. **pom.xml** - Added Spring Security dependencies
2. **NoteController.java** - Added @PreAuthorize for admin-only operations
3. **WebController.java** - Added login page route
4. **notes.html** - Added user info and logout button
5. **notes.js** - Added role checking and conditional button display

---

## 🎨 UI Changes

### Navigation Bar
- Shows current username and role: `👤 admin (Admin)` or `👤 user (User)`
- Logout button in red color

### Notes Page
- **Admin users**: See Edit and Delete buttons on each note
- **Regular users**: No Edit/Delete buttons (view-only mode)

### Login Page
- Modern gradient design
- Clean and professional interface
- Demo credentials displayed for easy testing
- Error/success messages

---

## 🔧 Technical Details

### Authentication Flow
1. User visits any protected page
2. Spring Security redirects to `/login`
3. User enters credentials
4. Spring Security validates against database
5. Password is checked using BCrypt
6. Session is created on successful login
7. User is redirected to requested page

### Authorization Flow
1. Frontend calls `/api/auth/user` to get current user info
2. JavaScript stores `isAdmin` flag
3. Edit/Delete buttons are conditionally rendered based on role
4. Backend validates role using `@PreAuthorize("hasRole('ADMIN')")`
5. Unauthorized requests return 403 Forbidden

---

## 📊 Database Schema

### app_users Table
```sql
CREATE TABLE app_users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE
);
```

---

## 🧪 Testing the System

### Test Case 1: Admin Login
1. Login as `admin` / `admin123`
2. Navigate to Notes page
3. ✅ Verify Edit and Delete buttons are visible
4. ✅ Try editing a note - should work
5. ✅ Try deleting a note - should work

### Test Case 2: User Login
1. Login as `user` / `user123`
2. Navigate to Notes page
3. ✅ Verify Edit and Delete buttons are NOT visible
4. ✅ Try accessing edit API directly - should get 403 Forbidden

### Test Case 3: Logout
1. Click Logout button
2. ✅ Verify redirected to login page with success message
3. ✅ Try accessing protected page - should redirect to login

---

## 🔐 Security Best Practices Implemented

1. ✅ **Password Encryption**: BCrypt with salt
2. ✅ **Role-Based Access Control**: Admin vs User roles
3. ✅ **Method-Level Security**: @PreAuthorize annotations
4. ✅ **Session Management**: Secure session handling
5. ✅ **CSRF Protection**: Disabled for API (enable in production)
6. ✅ **SQL Injection Prevention**: JPA parameterized queries
7. ✅ **XSS Prevention**: HTML escaping in frontend

---

## 📝 Notes

- CSRF is currently disabled for easier API testing
- In production, enable CSRF protection
- Consider adding "Remember Me" functionality
- Consider adding password reset feature
- Consider adding user registration page

---

## 🎉 Summary

The application now has a complete authentication and authorization system:
- ✅ Secure login page
- ✅ Two default users (admin and regular user)
- ✅ Role-based access control
- ✅ Admin-only edit/delete operations
- ✅ Beautiful UI with user info display
- ✅ Automatic password encryption
- ✅ Session management

**You're all set! Start the application and test the login system!** 🚀

