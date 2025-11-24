# MusicGuard - Music Rights Management System

A comprehensive platform for Sri Lankan music copyright management, song rights tracking, event setlists, performance verification, and automated royalty distribution.

## Project Overview

MusicGuard is a full-stack application that enables:
- **Artists** to register songs and manage rights
- **Organizers** to create events and submit performance reports
- **Administrators** to approve songs and verify events
- **Rights Holders** to track royalty earnings
- **Legal Teams** to calculate and distribute royalties

## Tech Stack

### Backend
- Java 17
- Spring Boot 3.2.0
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL (Supabase)
- Maven
- Lombok & ModelMapper

### Frontend
- Angular 17 (Standalone Components)
- TypeScript
- RxJS
- Reactive Forms
- JWT Authentication

## Project Structure

```
MusicGuard LK/
├── backend/                 # Spring Boot backend
│   ├── src/
│   │   └── main/
│   │       ├── java/com/musicrights/
│   │       │   ├── config/
│   │       │   ├── controllers/
│   │       │   ├── dto/
│   │       │   ├── entities/
│   │       │   ├── repositories/
│   │       │   ├── services/
│   │       │   └── security/
│   │       └── resources/
│   └── pom.xml
│
└── frontend/                # Angular frontend
    ├── src/
    │   ├── app/
    │   │   ├── core/
    │   │   └── features/
    │   └── environments/
    └── package.json
```

## Quick Start

### Prerequisites
- Java 17+
- Node.js 18+
- Maven 3.6+
- Angular CLI 17+
- PostgreSQL (or Supabase account)

### Backend Setup

1. Navigate to backend directory:
```bash
cd backend
```

2. Configure database in `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://db.YOUR_PROJECT.supabase.co:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD
```

3. Run the application:
```bash
mvn spring-boot:run
```

Backend will run on `http://localhost:8080`

### Frontend Setup

1. Navigate to frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start development server:
```bash
npm start
```

Frontend will run on `http://localhost:4200`

## Key Features

### Authentication & Authorization
- JWT-based authentication
- Role-based access control (5 user roles)
- Secure password encryption
- Protected API endpoints

### Song Management
- Song registration and approval
- Rights contributor tracking
- Percentage-based ownership
- Metadata management

### Event Management
- Event creation and approval
- Setlist management
- Date and location tracking
- Organizer assignment

### Performance Validation
- Performance report submission
- Violation detection
- Admin verification
- Automated compliance checking

### Royalty Distribution
- Percentage-based calculations
- Multi-contributor support
- Event-based distribution
- Payment tracking

## User Roles

1. **ARTIST** - Register songs, manage rights
2. **RIGHTS_HOLDER** - Track contributions and royalties
3. **ORGANIZER** - Create events, submit reports
4. **ADMIN** - System approvals and verification
5. **LEGAL** - Royalty calculations and compliance

## API Documentation

### Base URL
```
http://localhost:8080/api
```

### Key Endpoints
- `/auth/*` - Authentication
- `/songs/*` - Song management
- `/events/*` - Event operations
- `/performance-reports/*` - Performance tracking
- `/royalties/*` - Royalty calculations

See individual README files in backend and frontend folders for complete API documentation.

## Database Schema

### Core Entities
- **users** - User accounts and authentication
- **artists** - Artist profiles and metadata
- **songs** - Song catalog with approval status
- **song_rights** - Rights ownership tracking
- **events** - Event information and status
- **event_songs** - Event setlist management
- **performance_reports** - Performance validation
- **royalties** - Royalty distribution records

## Development Workflow

1. **Backend Development**
   - Modify entities, services, or controllers
   - Run tests: `mvn test`
   - Build: `mvn clean install`

2. **Frontend Development**
   - Create/modify components
   - Update services for API integration
   - Test in browser: `http://localhost:4200`

3. **Testing Flow**
   - Start backend server
   - Start frontend dev server
   - Register users with different roles
   - Test role-specific features

## Security Features

- JWT token-based authentication
- Password encryption with BCrypt
- CORS configuration for Angular frontend
- Role-based endpoint protection
- HTTP-only authentication flow

## Deployment

### Backend Deployment
```bash
mvn clean package
java -jar target/musicguard-backend-1.0.0.jar
```

### Frontend Deployment
```bash
ng build --configuration production
# Deploy dist/ folder to web server
```

## Contributing

This is an initial scaffold project. To contribute:
1. Implement additional features
2. Add comprehensive testing
3. Enhance error handling
4. Improve UI/UX
5. Add data visualization
6. Implement file uploads
7. Add notification system

## Future Enhancements

- [ ] Real-time notifications
- [ ] Advanced analytics dashboard
- [ ] File upload for documents
- [ ] Email notifications
- [ ] Payment gateway integration
- [ ] Mobile app (React Native/Flutter)
- [ ] Audit logging
- [ ] Advanced reporting
- [ ] Multi-language support
- [ ] Two-factor authentication

## License

This project is created as a starter template for music rights management systems.

## Support

For questions or issues:
- Check the README files in backend/ and frontend/ directories
- Review the code comments and documentation
- Test the API endpoints using Postman or similar tools

---

**Note:** This is a complete starter project with all boilerplate code. Configure your database, update security settings, and extend features as needed for your specific use case.
