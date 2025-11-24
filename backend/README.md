# MusicGuard - Music Rights Management System

## Backend (Spring Boot)

A comprehensive music rights management and event performance validation system for Sri Lankan music copyright management, song rights tracking, event setlists, performance verification, and automated royalty distribution.

### Tech Stack
- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security with JWT**
- **Spring Data JPA**
- **PostgreSQL (Supabase)**
- **Maven**
- **Lombok**
- **ModelMapper**

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- PostgreSQL database (or Supabase account)

### Project Structure
```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/musicrights/
│   │   │   ├── config/          # Security & App Configuration
│   │   │   ├── controllers/     # REST Controllers
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── entities/        # JPA Entities
│   │   │   ├── enums/           # Enumerations
│   │   │   ├── exceptions/      # Exception Handling
│   │   │   ├── repositories/    # Spring Data Repositories
│   │   │   ├── security/        # JWT & Security Components
│   │   │   └── services/        # Business Logic
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

### Configuration

#### Database Setup (Supabase)
1. Create a Supabase account and project
2. Get your database connection details
3. Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://db.YOUR_SUPABASE_PROJECT.supabase.co:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=YOUR_SUPABASE_PASSWORD
```

#### JWT Configuration
Update the JWT secret in `application.properties`:
```properties
jwt.secret=YOUR_JWT_SECRET_KEY_MINIMUM_256_BITS_CHANGE_THIS_IN_PRODUCTION
jwt.expiration=86400000
```

### Running the Application

1. **Clone the repository**
```bash
cd backend
```

2. **Build the project**
```bash
mvn clean install
```

3. **Run the application**
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### API Endpoints

#### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login

#### Songs
- `GET /api/songs` - Get all songs
- `GET /api/songs/approved` - Get approved songs
- `POST /api/songs` - Create new song (Artist/Admin)
- `PUT /api/songs/{id}/approve` - Approve song (Admin)
- `POST /api/songs/rights` - Add song rights
- `GET /api/songs/{songId}/rights` - Get song rights

#### Events
- `GET /api/events` - Get all events
- `POST /api/events` - Create event (Organizer/Admin)
- `PUT /api/events/{id}/approve` - Approve event (Admin)
- `GET /api/events/organizer/{organizerId}` - Get organizer's events

#### Performance Reports
- `POST /api/performance-reports` - Submit performance report
- `GET /api/performance-reports/event/{eventId}` - Get event report
- `PUT /api/performance-reports/{reportId}/verify` - Verify report (Admin)

#### Royalties
- `POST /api/royalties/calculate` - Calculate royalties (Admin/Legal)
- `GET /api/royalties/event/{eventId}` - Get event royalties
- `GET /api/royalties/contributor/{contributorId}` - Get contributor royalties

### User Roles
- **ARTIST** - Upload songs, manage rights
- **RIGHTS_HOLDER** - View royalties and contributions
- **ORGANIZER** - Create events, submit performance reports
- **ADMIN** - Approve songs/events, verify reports
- **LEGAL** - Calculate and manage royalties

### Database Schema

#### Core Tables
- `users` - User accounts
- `artists` - Artist profiles
- `songs` - Song catalog
- `song_rights` - Rights contributors and percentages
- `events` - Event information
- `event_songs` - Event setlists
- `performance_reports` - Event performance validation
- `royalties` - Royalty distribution records

### Security
- JWT-based authentication
- Role-based access control (RBAC)
- BCrypt password encryption
- CORS configured for Angular frontend

### Testing
```bash
mvn test
```

### Building for Production
```bash
mvn clean package
java -jar target/musicguard-backend-1.0.0.jar
```
