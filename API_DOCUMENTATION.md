# 📡 API Documentation - Note-Taking Application

## Base URL
```
http://localhost:8080/api
```

## Response Format
All responses are in JSON format.

---

## 👤 User Endpoints

### 1. Create User
**Endpoint:** `POST /api/users`

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "contact": "1234567890"
}
```

**Response (201 Created):**
```json
{
  "userId": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "contact": "1234567890",
  "joinDate": "2024-01-15T10:30:00",
  "notes": []
}
```

**Error Response (400 Bad Request):**
```json
{
  "error": "Email already exists: john.doe@example.com"
}
```

---

### 2. Get All Users
**Endpoint:** `GET /api/users`

**Response (200 OK):**
```json
[
  {
    "userId": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "contact": "1234567890",
    "joinDate": "2024-01-15T10:30:00",
    "notes": []
  },
  {
    "userId": 2,
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "contact": "0987654321",
    "joinDate": "2024-01-16T14:20:00",
    "notes": []
  }
]
```

---

### 3. Get User by ID
**Endpoint:** `GET /api/users/{id}`

**Example:** `GET /api/users/1`

**Response (200 OK):**
```json
{
  "userId": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "contact": "1234567890",
  "joinDate": "2024-01-15T10:30:00",
  "notes": []
}
```

**Error Response (404 Not Found):**
```json
{
  "error": "User not found with ID: 1"
}
```

---

### 4. Update User
**Endpoint:** `PUT /api/users/{id}`

**Example:** `PUT /api/users/1`

**Request Body:**
```json
{
  "name": "John Updated",
  "email": "john.updated@example.com",
  "contact": "9999999999"
}
```

**Response (200 OK):**
```json
{
  "userId": 1,
  "name": "John Updated",
  "email": "john.updated@example.com",
  "contact": "9999999999",
  "joinDate": "2024-01-15T10:30:00",
  "notes": []
}
```

---

### 5. Delete User
**Endpoint:** `DELETE /api/users/{id}`

**Example:** `DELETE /api/users/1`

**Response (200 OK):**
```json
{
  "message": "User deleted successfully"
}
```

**Note:** Deleting a user will also delete all their notes (cascade delete).

---

### 6. Check Email Exists
**Endpoint:** `GET /api/users/check-email?email={email}`

**Example:** `GET /api/users/check-email?email=john@example.com`

**Response (200 OK):**
```json
{
  "exists": true
}
```

---

## 📝 Note Endpoints

### 1. Create Note
**Endpoint:** `POST /api/notes?userId={userId}`

**Example:** `POST /api/notes?userId=1`

**Request Body:**
```json
{
  "title": "My First Note",
  "content": "This is the content of my first note. It can be as long as needed.",
  "category": "Personal"
}
```

**Response (201 Created):**
```json
{
  "noteId": 1,
  "userId": 1,
  "title": "My First Note",
  "content": "This is the content of my first note. It can be as long as needed.",
  "category": "Personal",
  "createdAt": "2024-01-15T11:00:00",
  "updatedAt": "2024-01-15T11:00:00"
}
```

---

### 2. Get All Notes
**Endpoint:** `GET /api/notes`

**Response (200 OK):**
```json
[
  {
    "noteId": 1,
    "userId": 1,
    "title": "My First Note",
    "content": "This is the content of my first note.",
    "category": "Personal",
    "createdAt": "2024-01-15T11:00:00",
    "updatedAt": "2024-01-15T11:00:00"
  },
  {
    "noteId": 2,
    "userId": 1,
    "title": "Work Meeting",
    "content": "Meeting notes from today's standup.",
    "category": "Work",
    "createdAt": "2024-01-15T12:00:00",
    "updatedAt": "2024-01-15T12:00:00"
  }
]
```

---

### 3. Get Notes by User
**Endpoint:** `GET /api/notes?userId={userId}`

**Example:** `GET /api/notes?userId=1`

**Response (200 OK):**
```json
[
  {
    "noteId": 1,
    "userId": 1,
    "title": "My First Note",
    "content": "This is the content of my first note.",
    "category": "Personal",
    "createdAt": "2024-01-15T11:00:00",
    "updatedAt": "2024-01-15T11:00:00"
  }
]
```

---

### 4. Get Note by ID
**Endpoint:** `GET /api/notes/{id}`

**Example:** `GET /api/notes/1`

**Response (200 OK):**
```json
{
  "noteId": 1,
  "userId": 1,
  "title": "My First Note",
  "content": "This is the content of my first note.",
  "category": "Personal",
  "createdAt": "2024-01-15T11:00:00",
  "updatedAt": "2024-01-15T11:00:00"
}
```

---

### 5. Update Note
**Endpoint:** `PUT /api/notes/{id}`

**Example:** `PUT /api/notes/1`

**Request Body:**
```json
{
  "title": "Updated Title",
  "content": "Updated content for the note.",
  "category": "Work"
}
```

**Response (200 OK):**
```json
{
  "noteId": 1,
  "userId": 1,
  "title": "Updated Title",
  "content": "Updated content for the note.",
  "category": "Work",
  "createdAt": "2024-01-15T11:00:00",
  "updatedAt": "2024-01-15T13:30:00"
}
```

---

### 6. Delete Note
**Endpoint:** `DELETE /api/notes/{id}`

**Example:** `DELETE /api/notes/1`

**Response (200 OK):**
```json
{
  "message": "Note deleted successfully"
}
```

---

### 7. Search Notes
**Endpoint:** `GET /api/notes/search?keyword={keyword}`

**Example:** `GET /api/notes/search?keyword=meeting`

**Response (200 OK):**
```json
[
  {
    "noteId": 2,
    "userId": 1,
    "title": "Work Meeting",
    "content": "Meeting notes from today's standup.",
    "category": "Work",
    "createdAt": "2024-01-15T12:00:00",
    "updatedAt": "2024-01-15T12:00:00"
  }
]
```

**Note:** Searches in both title and category fields (case-insensitive).

---

### 8. Get Notes by Category
**Endpoint:** `GET /api/notes/category/{category}`

**Example:** `GET /api/notes/category/Work`

**Response (200 OK):**
```json
[
  {
    "noteId": 2,
    "userId": 1,
    "title": "Work Meeting",
    "content": "Meeting notes from today's standup.",
    "category": "Work",
    "createdAt": "2024-01-15T12:00:00",
    "updatedAt": "2024-01-15T12:00:00"
  }
]
```

---

## 📊 Report Endpoints

### 1. Get Recent Notes
**Endpoint:** `GET /api/reports/recent-notes`

**Response (200 OK):**
```json
[
  {
    "noteId": 10,
    "userId": 2,
    "title": "Latest Note",
    "content": "This is the most recent note.",
    "category": "Personal",
    "createdAt": "2024-01-15T15:00:00",
    "updatedAt": "2024-01-15T15:00:00"
  }
]
```

**Note:** Returns the 10 most recent notes ordered by creation date.

---

### 2. Get Notes After Date
**Endpoint:** `GET /api/reports/notes-after?days={days}`

**Example:** `GET /api/reports/notes-after?days=7`

**Response (200 OK):**
```json
[
  {
    "noteId": 8,
    "userId": 1,
    "title": "Recent Note",
    "content": "Created in the last 7 days.",
    "category": "Work",
    "createdAt": "2024-01-14T10:00:00",
    "updatedAt": "2024-01-14T10:00:00"
  }
]
```

**Default:** If `days` parameter is not provided, defaults to 7 days.

---

## 🔒 Validation Rules

### User Validation
- **name**: Required, 2-50 characters
- **email**: Required, valid email format, unique
- **contact**: Optional, max 20 characters

### Note Validation
- **title**: Required, 1-100 characters
- **content**: Required, no length limit
- **category**: Optional, max 50 characters
- **userId**: Required (when creating)

---

## ⚠️ Error Codes

| Status Code | Description |
|-------------|-------------|
| 200 | Success |
| 201 | Created |
| 400 | Bad Request (validation error) |
| 404 | Not Found |
| 500 | Internal Server Error |

---

## 🧪 Testing with cURL

### Create User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test@example.com","contact":"1234567890"}'
```

### Get All Users
```bash
curl http://localhost:8080/api/users
```

### Create Note
```bash
curl -X POST "http://localhost:8080/api/notes?userId=1" \
  -H "Content-Type: application/json" \
  -d '{"title":"Test Note","content":"Test content","category":"Test"}'
```

### Search Notes
```bash
curl "http://localhost:8080/api/notes/search?keyword=test"
```

### Update Note
```bash
curl -X PUT http://localhost:8080/api/notes/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Updated","content":"Updated content","category":"Work"}'
```

### Delete Note
```bash
curl -X DELETE http://localhost:8080/api/notes/1
```

---

## 📝 Notes

- All timestamps are in ISO 8601 format
- CORS is enabled for all origins (development mode)
- All endpoints return JSON
- Validation errors return detailed error messages
- Cascade delete: Deleting a user deletes all their notes

---

**Happy API Testing! 🚀**

