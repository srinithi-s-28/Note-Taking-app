# 🔐 Separate Login Pages - Admin & User

## Overview
The Note-Taking Application now features **separate login pages** for Admin and User roles with a beautiful login choice page to select between them.

---

## 🎯 Features

### 1. **Login Choice Page** (Landing Page)
- Beautiful landing page with two options
- Users select whether they are Admin or Regular User
- Responsive design with hover effects
- Color-coded options (Red for Admin, Green for User)

### 2. **Admin Login Page**
- **Color Scheme**: Red gradient (#ff6b6b to #ee5a6f)
- **Icon**: 👨‍💼 (Admin icon)
- **Title**: "Admin Login"
- **Subtitle**: "Administrator Access"
- **Features**:
  - Full access to manage all notes
  - Edit and delete any note
  - Manage users
  - Back button to login choice page

### 3. **User Login Page**
- **Color Scheme**: Green gradient (#51cf66 to #37b24d)
- **Icon**: 👤 (User icon)
- **Title**: "User Login"
- **Subtitle**: "Access Your Notes"
- **Features**:
  - View and create notes
  - Cannot edit or delete notes
  - Back button to login choice page

---

## 🌐 URL Routes

| Route | Page | Description |
|-------|------|-------------|
| `/login` | Login Choice | Main login landing page |
| `/login/choice` | Login Choice | Same as /login |
| `/login/admin` | Admin Login | Admin-specific login page |
| `/login/user` | User Login | User-specific login page |

---

## 🎨 Design Details

### Login Choice Page
```
┌─────────────────────────────────────┐
│   📝 Note Taking App                │
│   Choose your login type            │
├─────────────────────────────────────┤
│                                     │
│  ┌──────────────┐  ┌──────────────┐│
│  │   👨‍💼 Admin   │  │   👤 User    ││
│  │   Login      │  │   Login      ││
│  │ Full access  │  │ View & create││
│  └──────────────┘  └──────────────┘│
│                                     │
└─────────────────────────────────────┘
```

### Admin Login Page (Red Theme)
```
┌─────────────────────────────────────┐
│   👨‍💼 Admin Login                    │
│   Administrator Access              │
├─────────────────────────────────────┤
│                                     │
│  Username: [________________]       │
│  Password: [________________]       │
│                                     │
│  [Sign In as Admin]                 │
│  ← Back to Login Choice             │
│                                     │
└─────────────────────────────────────┘
```

### User Login Page (Green Theme)
```
┌─────────────────────────────────────┐
│   👤 User Login                     │
│   Access Your Notes                 │
├─────────────────────────────────────┤
│                                     │
│  Username: [________________]       │
│  Password: [________________]       │
│                                     │
│  [Sign In]                          │
│  ← Back to Login Choice             │
│                                     │
└─────────────────────────────────────┘
```

---

## 🔑 Default Credentials

### Admin Account
- **Username**: `admin`
- **Password**: `admin123`
- **Access**: Full control over all notes

### User Account
- **Username**: `user`
- **Password**: `user123`
- **Access**: View and create notes only

---

## 🚀 How to Use

### Step 1: Start Application
```bash
mvn spring-boot:run
```

### Step 2: Access Login
- Open browser: `http://localhost:8080`
- You'll see the **Login Choice Page**

### Step 3: Choose Login Type
- Click **Admin Login** (Red button) for admin access
- Click **User Login** (Green button) for user access

### Step 4: Enter Credentials
- **For Admin**: username=`admin`, password=`admin123`
- **For User**: username=`user`, password=`user123`

### Step 5: Access Application
- After login, you'll be redirected to the home page
- Navigate to Notes page to see your permissions

---

## 📁 Files Created/Modified

### New Files
1. **login-choice.html** - Login choice landing page
2. **login-admin.html** - Admin-specific login page (Red theme)
3. **login-user.html** - User-specific login page (Green theme)

### Modified Files
1. **WebController.java** - Added routes for new login pages
   - `/login/choice` - Login choice page
   - `/login/admin` - Admin login page
   - `/login/user` - User login page
   - `/login` - Redirects to login choice

---

## 🎨 Color Schemes

### Admin Login (Red)
- **Primary**: #ff6b6b
- **Secondary**: #ee5a6f
- **Hover Effect**: Darker red with shadow

### User Login (Green)
- **Primary**: #51cf66
- **Secondary**: #37b24d
- **Hover Effect**: Darker green with shadow

### Login Choice (Purple)
- **Primary**: #667eea
- **Secondary**: #764ba2
- **Admin Option**: Red hover effect
- **User Option**: Green hover effect

---

## 🧪 Testing Scenarios

### Scenario 1: Admin Login
1. Go to `http://localhost:8080`
2. Click "Admin Login" (Red button)
3. Enter: `admin` / `admin123`
4. ✅ Should see Edit and Delete buttons on notes

### Scenario 2: User Login
1. Go to `http://localhost:8080`
2. Click "User Login" (Green button)
3. Enter: `user` / `user123`
4. ✅ Should NOT see Edit and Delete buttons

### Scenario 3: Back Navigation
1. On any login page, click "← Back to Login Choice"
2. ✅ Should return to login choice page

### Scenario 4: Invalid Credentials
1. Enter wrong username/password
2. ✅ Should show error message
3. ✅ Should stay on same login page

---

## 🔒 Security Features

- ✅ Separate login pages for different roles
- ✅ Role-based access control
- ✅ Password encryption with BCrypt
- ✅ Session management
- ✅ CSRF protection
- ✅ SQL injection prevention

---

## 📱 Responsive Design

All login pages are fully responsive:
- ✅ Desktop (1200px+)
- ✅ Tablet (768px - 1199px)
- ✅ Mobile (< 768px)

On mobile, the login choice page stacks vertically for better usability.

---

## 🎯 User Experience Flow

```
User visits http://localhost:8080
        ↓
    [Login Choice Page]
        ↓
    ┌───┴───┐
    ↓       ↓
[Admin]   [User]
Login     Login
    ↓       ↓
    └───┬───┘
        ↓
    [Home Page]
        ↓
    [Notes Page]
        ↓
    [View/Edit/Delete based on role]
```

---

## 💡 Tips

1. **Easy Navigation**: Back buttons on both login pages
2. **Clear Visual Distinction**: Different colors for different roles
3. **Responsive**: Works on all devices
4. **Accessible**: Clear labels and error messages
5. **Professional**: Modern gradient design

---

## 🎉 Summary

Your Note-Taking App now has:
- ✅ Beautiful login choice page
- ✅ Separate admin login page (Red theme)
- ✅ Separate user login page (Green theme)
- ✅ Easy navigation between pages
- ✅ Role-based access control
- ✅ Professional UI/UX design

**Start the application and enjoy the new login experience!** 🚀

