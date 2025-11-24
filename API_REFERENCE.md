# MusicGuard API Reference

Quick reference guide for all API endpoints.

## Base URL
```
http://localhost:8080/api
```

## Authentication
All endpoints except `/auth/*` require JWT token in header:
```
Authorization: Bearer <your-jwt-token>
```

---

## 🔐 Authentication Endpoints

### Register User
```http
POST /api/auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "ARTIST",
  "stageName": "JohnMusic"  // Required only for ARTIST role
}

Response: 201 Created
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "email": "john@example.com",
  "name": "John Doe",
  "role": "ARTIST",
  "userId": 1
}
```

### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "password123"
}

Response: 200 OK
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "email": "john@example.com",
  "name": "John Doe",
  "role": "ARTIST",
  "userId": 1
}
```

---

## 🎵 Song Management

### Create Song
```http
POST /api/songs
Authorization: Bearer <token>
Content-Type: application/json
Roles: ARTIST, ADMIN

{
  "title": "My New Song",
  "artistId": 1,
  "releaseYear": 2024
}

Response: 201 Created
{
  "id": 1,
  "title": "My New Song",
  "artistId": 1,
  "artistName": "JohnMusic",
  "releaseYear": 2024,
  "isApproved": false,
  "rights": []
}
```

### Get All Songs
```http
GET /api/songs
Authorization: Bearer <token>

Response: 200 OK
[
  {
    "id": 1,
    "title": "My New Song",
    "artistId": 1,
    "artistName": "JohnMusic",
    "releaseYear": 2024,
    "isApproved": false,
    "rights": []
  }
]
```

### Get Approved Songs Only
```http
GET /api/songs/approved
Authorization: Bearer <token>

Response: 200 OK
[
  // Only approved songs
]
```

### Get Song by ID
```http
GET /api/songs/{id}
Authorization: Bearer <token>

Response: 200 OK
{
  "id": 1,
  "title": "My New Song",
  // ... other fields
}
```

### Get Songs by Artist
```http
GET /api/songs/artist/{artistId}
Authorization: Bearer <token>

Response: 200 OK
[
  // Artist's songs
]
```

### Approve Song (Admin Only)
```http
PUT /api/songs/{id}/approve
Authorization: Bearer <token>
Roles: ADMIN

Response: 200 OK
{
  "id": 1,
  "title": "My New Song",
  "isApproved": true,
  // ... other fields
}
```

### Add Song Rights
```http
POST /api/songs/rights
Authorization: Bearer <token>
Content-Type: application/json
Roles: ARTIST, RIGHTS_HOLDER, ADMIN

{
  "songId": 1,
  "contributorName": "John Composer",
  "contributionType": "COMPOSER",
  "percentage": 40.0
}

Response: 201 Created
{
  "id": 1,
  "songId": 1,
  "contributorName": "John Composer",
  "contributionType": "COMPOSER",
  "percentage": 40.0
}
```

**Contribution Types:**
- `COMPOSER`
- `LYRICIST`
- `PERFORMER`
- `PRODUCER`
- `OTHER`

### Get Song Rights
```http
GET /api/songs/{songId}/rights
Authorization: Bearer <token>

Response: 200 OK
[
  {
    "id": 1,
    "songId": 1,
    "contributorName": "John Composer",
    "contributionType": "COMPOSER",
    "percentage": 40.0
  }
]
```

---

## 🎪 Event Management

### Create Event
```http
POST /api/events
Authorization: Bearer <token>
Content-Type: application/json
Roles: ORGANIZER, ADMIN

{
  "organizerId": 2,
  "name": "Summer Music Festival",
  "location": "Colombo, Sri Lanka",
  "date": "2024-08-15",
  "songIds": [1, 2, 3]
}

Response: 201 Created
{
  "id": 1,
  "organizerId": 2,
  "organizerName": "Event Organizer",
  "name": "Summer Music Festival",
  "location": "Colombo, Sri Lanka",
  "date": "2024-08-15",
  "isApproved": false,
  "songTitles": ["Song 1", "Song 2", "Song 3"]
}
```

### Get All Events
```http
GET /api/events
Authorization: Bearer <token>

Response: 200 OK
[
  {
    "id": 1,
    "organizerId": 2,
    "name": "Summer Music Festival",
    // ... other fields
  }
]
```

### Get Event by ID
```http
GET /api/events/{id}
Authorization: Bearer <token>

Response: 200 OK
{
  "id": 1,
  "name": "Summer Music Festival",
  // ... other fields
}
```

### Get Events by Organizer
```http
GET /api/events/organizer/{organizerId}
Authorization: Bearer <token>
Roles: ORGANIZER, ADMIN

Response: 200 OK
[
  // Organizer's events
]
```

### Approve Event (Admin Only)
```http
PUT /api/events/{id}/approve
Authorization: Bearer <token>
Roles: ADMIN

Response: 200 OK
{
  "id": 1,
  "isApproved": true,
  // ... other fields
}
```

---

## 📊 Performance Reports

### Submit Performance Report
```http
POST /api/performance-reports
Authorization: Bearer <token>
Content-Type: application/json
Roles: ORGANIZER, ADMIN

{
  "eventId": 1,
  "performedSongIds": [1, 2, 3],
  "notes": "All songs performed successfully"
}

Response: 201 Created
{
  "id": 1,
  "eventId": 1,
  "eventName": "Summer Music Festival",
  "verifiedByAdmin": false,
  "violations": "No violations detected",
  "hasViolations": false
}
```

**Note:** The system automatically checks if performed songs match the approved setlist. If unauthorized songs were played, violations will be flagged.

### Get Report by Event ID
```http
GET /api/performance-reports/event/{eventId}
Authorization: Bearer <token>

Response: 200 OK
{
  "id": 1,
  "eventId": 1,
  "eventName": "Summer Music Festival",
  "verifiedByAdmin": false,
  "violations": "No violations detected",
  "hasViolations": false
}
```

### Verify Report (Admin Only)
```http
PUT /api/performance-reports/{reportId}/verify
Authorization: Bearer <token>
Roles: ADMIN

Response: 200 OK
{
  "id": 1,
  "verifiedByAdmin": true,
  // ... other fields
}
```

---

## 💰 Royalty Management

### Calculate Royalties
```http
POST /api/royalties/calculate?eventId=1&totalRevenue=10000.00
Authorization: Bearer <token>
Roles: ADMIN, LEGAL

Response: 200 OK
[
  {
    "id": 1,
    "eventId": 1,
    "eventName": "Summer Music Festival",
    "songId": 1,
    "songTitle": "My New Song",
    "contributorName": "John Composer",
    "amount": 1333.33,
    "percentage": 40.0
  },
  // ... more royalty records
]
```

**Calculation Logic:**
1. Total revenue is divided equally among all performed songs
2. Each song's revenue is split according to rights percentages
3. Each contributor receives their percentage share

### Get Royalties by Event
```http
GET /api/royalties/event/{eventId}
Authorization: Bearer <token>

Response: 200 OK
[
  // All royalties for this event
]
```

### Get Royalties by Contributor
```http
GET /api/royalties/contributor/{contributorId}
Authorization: Bearer <token>
Roles: RIGHTS_HOLDER, ADMIN

Response: 200 OK
[
  // All royalties for this contributor
]
```

---

## 🔒 User Roles & Permissions

### ARTIST
**Can:**
- Create songs
- Add song rights
- View own songs
- View events

### RIGHTS_HOLDER
**Can:**
- Add song rights
- View royalties
- View songs

### ORGANIZER
**Can:**
- Create events
- Submit performance reports
- View own events

### ADMIN
**Can:**
- All operations
- Approve songs
- Approve events
- Verify reports
- Calculate royalties

### LEGAL
**Can:**
- Calculate royalties
- View performance reports
- View all royalties

---

## ❌ Error Responses

### 400 Bad Request
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "email": "Email must be valid",
    "password": "Password must be at least 6 characters"
  }
}
```

### 401 Unauthorized
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Invalid email or password"
}
```

### 403 Forbidden
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access denied"
}
```

### 404 Not Found
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Song not found with id: 999"
}
```

### 409 Conflict
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 409,
  "error": "Conflict",
  "message": "User with email test@example.com already exists"
}
```

### 500 Internal Server Error
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "An unexpected error occurred"
}
```

---

## 📝 Testing with cURL

### Register and Login
```bash
# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "password": "password123",
    "role": "ARTIST",
    "stageName": "TestArtist"
  }'

# Login (save the token)
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

### Use Token for Authenticated Requests
```bash
# Replace YOUR_TOKEN with actual token from login response
TOKEN="eyJhbGciOiJIUzUxMiJ9..."

# Get all songs
curl -X GET http://localhost:8080/api/songs \
  -H "Authorization: Bearer $TOKEN"

# Create a song
curl -X POST http://localhost:8080/api/songs \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Song",
    "artistId": 1,
    "releaseYear": 2024
  }'
```

---

## 🔍 Postman Collection

Import this into Postman for easy testing:

1. Create new Collection: "MusicGuard API"
2. Set Collection Variables:
   - `baseUrl`: `http://localhost:8080/api`
   - `token`: (will be set after login)
3. Add requests from this document
4. Use `{{baseUrl}}` and `{{token}}` in requests

---

## 📌 Quick Tips

1. **Always include JWT token** (except auth endpoints)
2. **Check user role** before calling restricted endpoints
3. **Validate data** before sending to reduce 400 errors
4. **Handle errors gracefully** in your frontend
5. **Store token securely** (localStorage or sessionStorage)
6. **Refresh token** when it expires (implement if needed)

---

For more details, see:
- Backend README: `backend/README.md`
- Setup Guide: `SETUP_GUIDE.md`
- Main README: `README.md`
