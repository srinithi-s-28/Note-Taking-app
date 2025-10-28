# 🚀 Quick Start Guide - Note-Taking Application

## Step-by-Step Setup Instructions

### Step 1: Install Prerequisites

1. **Install Java 17 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Install MySQL 8.0 or higher**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Remember your root password during installation

3. **Install Maven** (if not already installed)
   - Download from: https://maven.apache.org/download.cgi
   - Verify installation: `mvn -version`

### Step 2: Setup MySQL Database

**Option A: Using MySQL Command Line**

1. Open MySQL Command Line Client or Terminal
2. Login to MySQL:
   ```bash
   mysql -u root -p
   ```
3. Run the setup script:
   ```sql
   source database-setup.sql
   ```
   Or manually create the database:
   ```sql
   CREATE DATABASE notesdb;
   ```

**Option B: Using MySQL Workbench**

1. Open MySQL Workbench
2. Connect to your local MySQL server
3. Open the `database-setup.sql` file
4. Execute the script

### Step 3: Configure Application

1. Open `src/main/resources/application.properties`
2. Update MySQL credentials:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```

### Step 4: Build the Application

Open terminal in the project directory and run:

```bash
mvn clean install
```

This will:
- Download all dependencies
- Compile the code
- Run tests
- Create a JAR file in the `target` folder

### Step 5: Run the Application

**Option A: Using Maven**
```bash
mvn spring-boot:run
```

**Option B: Using JAR file**
```bash
java -jar target/note-taking-app-1.0.0.jar
```

### Step 6: Access the Application

Once the application starts, you'll see:
```
📝 Note Taking Application Started!
🌐 Application URL: http://localhost:8080
```

Open your browser and navigate to: **http://localhost:8080**

## 🎯 Using the Application

### 1. Create Users

1. Click on **"Manage Users"** or navigate to http://localhost:8080/users
2. Click **"+ Add New User"**
3. Fill in the form:
   - Name (required)
   - Email (required, must be unique)
   - Contact (optional)
4. Click **"Save User"**

### 2. Create Notes

1. Click on **"View Notes"** or navigate to http://localhost:8080/notes
2. Click **"+ Create New Note"**
3. Fill in the form:
   - Select User (required)
   - Title (required)
   - Category (optional, e.g., Work, Personal, Ideas)
   - Content (required)
4. Click **"Save Note"**

### 3. Search and Filter Notes

- **Search**: Enter keywords in the search box and click "Search"
- **Filter by User**: Select a user from the dropdown
- **Clear Filters**: Click "Clear Filters" to show all notes

### 4. View Note Details

- Click on any note card to view full details
- From the detail view, you can:
  - Edit the note
  - Delete the note
  - Close the view

## 🧪 Testing the API

### Using Browser (GET requests)

- Get all users: http://localhost:8080/api/users
- Get all notes: http://localhost:8080/api/notes
- Get recent notes: http://localhost:8080/api/reports/recent-notes

### Using curl (Command Line)

**Create a User:**
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Alice Johnson\",\"email\":\"alice@example.com\",\"contact\":\"1112223333\"}"
```

**Get All Users:**
```bash
curl http://localhost:8080/api/users
```

**Create a Note:**
```bash
curl -X POST "http://localhost:8080/api/notes?userId=1" \
  -H "Content-Type: application/json" \
  -d "{\"title\":\"My First Note\",\"content\":\"This is the content of my first note\",\"category\":\"Personal\"}"
```

**Search Notes:**
```bash
curl "http://localhost:8080/api/notes/search?keyword=first"
```

**Update a Note:**
```bash
curl -X PUT http://localhost:8080/api/notes/1 \
  -H "Content-Type: application/json" \
  -d "{\"title\":\"Updated Title\",\"content\":\"Updated content\",\"category\":\"Work\"}"
```

**Delete a Note:**
```bash
curl -X DELETE http://localhost:8080/api/notes/1
```

### Using Postman

1. Download Postman: https://www.postman.com/downloads/
2. Import the following endpoints:
   - POST http://localhost:8080/api/users
   - GET http://localhost:8080/api/users
   - POST http://localhost:8080/api/notes?userId=1
   - GET http://localhost:8080/api/notes
   - PUT http://localhost:8080/api/notes/{id}
   - DELETE http://localhost:8080/api/notes/{id}

## 🐛 Common Issues and Solutions

### Issue 1: Port 8080 already in use
**Solution:** Change the port in `application.properties`:
```properties
server.port=8081
```

### Issue 2: Cannot connect to MySQL
**Solutions:**
- Verify MySQL is running
- Check username and password in `application.properties`
- Ensure database `notesdb` exists
- Check if MySQL is running on port 3306

### Issue 3: Build fails
**Solutions:**
- Ensure Java 17+ is installed: `java -version`
- Clear Maven cache: `mvn clean`
- Delete `target` folder and rebuild

### Issue 4: Tables not created
**Solution:** 
- Check `spring.jpa.hibernate.ddl-auto=update` in `application.properties`
- Or manually run `database-setup.sql`

### Issue 5: Frontend not loading
**Solutions:**
- Clear browser cache
- Check browser console for errors (F12)
- Verify static resources are in `src/main/resources/static/`

## 📱 Application Features

✅ User registration and management
✅ Create, read, update, delete notes
✅ Categorize notes with tags
✅ Search notes by title or category
✅ Filter notes by user
✅ View recent notes
✅ Responsive design
✅ RESTful API
✅ Automatic timestamps

## 🎨 Customization

### Change Theme Colors

Edit `src/main/resources/static/css/style.css`:

```css
:root {
    --primary-color: #4a90e2;  /* Change this */
    --secondary-color: #50c878; /* Change this */
    --danger-color: #e74c3c;   /* Change this */
}
```

### Add New Categories

Categories are free-form text, but you can suggest defaults by modifying the notes form in `notes.html`.

## 📊 Database Management

### View Data in MySQL

```sql
USE notesdb;

-- View all users
SELECT * FROM users;

-- View all notes
SELECT * FROM notes;

-- View notes with user info
SELECT n.title, n.category, u.name as user_name, n.created_at
FROM notes n
JOIN users u ON n.user_id = u.user_id
ORDER BY n.created_at DESC;
```

### Backup Database

```bash
mysqldump -u root -p notesdb > notesdb_backup.sql
```

### Restore Database

```bash
mysql -u root -p notesdb < notesdb_backup.sql
```

## 🎓 Next Steps

1. ✅ Create your first user
2. ✅ Create some notes
3. ✅ Try searching and filtering
4. ✅ Explore the API endpoints
5. ✅ Customize the theme
6. ✅ Add more features!

## 📞 Support

If you encounter any issues:
1. Check the console logs
2. Review the troubleshooting section
3. Check MySQL connection
4. Verify all prerequisites are installed

---

**Happy Note Taking! 📝**

