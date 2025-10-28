# 📝 Note-Taking Application

A comprehensive Personal Note Management System built with Spring Boot, MySQL, and modern web technologies.

## 🌟 Features

- **User Management**: Register and manage multiple users
- **Note Creation**: Create, edit, and delete notes with titles, content, and categories
- **Search & Filter**: Find notes by title, category, or creation date
- **Categorization**: Organize notes with custom categories and tags
- **Responsive UI**: Modern, attractive interface with HTML/CSS/JavaScript
- **RESTful API**: Complete REST API for all operations

## 🛠️ Tech Stack

### Backend
- **Spring Boot 3.2.0** - Application framework
- **Spring Data JPA** - Database operations
- **MySQL** - Database
- **Lombok** - Reduce boilerplate code
- **Maven** - Build tool

### Frontend
- **HTML5** - Structure
- **CSS3** - Styling with modern gradients and animations
- **JavaScript (Vanilla)** - Dynamic functionality
- **Thymeleaf** - Template engine

## 📋 Prerequisites

Before running this application, ensure you have:

1. **Java 17** or higher installed
2. **MySQL 8.0** or higher installed and running
3. **Maven 3.6+** installed
4. **Git** (optional, for cloning)

## 🚀 Getting Started

### 1. Database Setup

Create a MySQL database:

```sql
CREATE DATABASE notesdb;
```

The application will automatically create the required tables on startup.

### 2. Configure Database Connection

Edit `src/main/resources/application.properties` and update the database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/notesdb?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Build the Application

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/note-taking-app-1.0.0.jar
```

### 5. Access the Application

- **Web Interface**: http://localhost:8080
- **API Base URL**: http://localhost:8080/api

## 📚 API Endpoints

### User Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users` | Create new user |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| PUT | `/api/users/{id}` | Update user |
| DELETE | `/api/users/{id}` | Delete user |
| GET | `/api/users/check-email?email={email}` | Check if email exists |

### Note Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/notes?userId={userId}` | Create new note |
| GET | `/api/notes` | Get all notes |
| GET | `/api/notes?userId={userId}` | Get notes by user |
| GET | `/api/notes/{id}` | Get note by ID |
| PUT | `/api/notes/{id}` | Update note |
| DELETE | `/api/notes/{id}` | Delete note |
| GET | `/api/notes/search?keyword={keyword}` | Search notes |
| GET | `/api/notes/category/{category}` | Get notes by category |

### Report Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/reports/recent-notes` | Get recent notes (last 10) |
| GET | `/api/reports/notes-after?days={days}` | Get notes created in last N days |

## 📊 Database Schema

### Users Table
```sql
CREATE TABLE users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    contact VARCHAR(20),
    join_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Notes Table
```sql
CREATE TABLE notes (
    note_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    category VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);
```

## 🎨 Project Structure

```
note-taking-app/
├── src/
│   ├── main/
│   │   ├── java/com/notesapp/
│   │   │   ├── controller/
│   │   │   │   ├── UserController.java
│   │   │   │   ├── NoteController.java
│   │   │   │   ├── ReportController.java
│   │   │   │   └── WebController.java
│   │   │   ├── service/
│   │   │   │   ├── UserService.java
│   │   │   │   └── NoteService.java
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   └── NoteRepository.java
│   │   │   ├── model/
│   │   │   │   ├── User.java
│   │   │   │   └── Note.java
│   │   │   └── NotesApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/style.css
│   │       │   └── js/
│   │       │       ├── home.js
│   │       │       ├── users.js
│   │       │       └── notes.js
│   │       ├── templates/
│   │       │   ├── index.html
│   │       │   ├── users.html
│   │       │   └── notes.html
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## 🔧 Configuration

### Application Properties

Key configurations in `application.properties`:

- **Server Port**: `server.port=8080`
- **Database URL**: `spring.datasource.url`
- **JPA Settings**: `spring.jpa.hibernate.ddl-auto=update`
- **Logging**: Configured for development

## 🧪 Testing the Application

### Using the Web Interface

1. Navigate to http://localhost:8080
2. Click "Manage Users" to create users
3. Click "View Notes" to create and manage notes
4. Use search and filter features to find notes

### Using API (with curl)

Create a user:
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","contact":"1234567890"}'
```

Create a note:
```bash
curl -X POST "http://localhost:8080/api/notes?userId=1" \
  -H "Content-Type: application/json" \
  -d '{"title":"My First Note","content":"This is my first note","category":"Personal"}'
```

## 🎯 Future Enhancements

- [ ] User authentication and authorization
- [ ] Role-based access control (User/Admin)
- [ ] Note pinning and favorites
- [ ] Rich text editor for notes
- [ ] Export notes to PDF/Text
- [ ] Note sharing functionality
- [ ] Tags and advanced filtering
- [ ] Dark mode support

## 🐛 Troubleshooting

### Database Connection Issues
- Ensure MySQL is running
- Verify database credentials in `application.properties`
- Check if port 3306 is available

### Port Already in Use
- Change the port in `application.properties`: `server.port=8081`

### Build Failures
- Ensure Java 17+ is installed: `java -version`
- Clear Maven cache: `mvn clean`

## 📝 License

This project is created for educational purposes.

## 👨‍💻 Author

Created with ❤️ using Spring Boot

## 🤝 Contributing

Feel free to fork this project and submit pull requests for any improvements!

---

**Happy Note Taking! 📝**

