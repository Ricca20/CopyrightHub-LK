# MusicGuard Frontend - Angular 17

Angular frontend application for the MusicGuard Music Rights Management System.

## Tech Stack
- **Angular 17** (Standalone Components)
- **TypeScript**
- **RxJS**
- **Angular Router**
- **Reactive Forms**
- **HTTP Client with Interceptors**

## Prerequisites
- Node.js 18+ 
- npm 9+
- Angular CLI 17+

## Installation

1. **Install dependencies**
```bash
cd frontend
npm install
```

2. **Install Angular CLI (if not installed)**
```bash
npm install -g @angular/cli@17
```

## Configuration

Update API endpoint in `src/environments/environment.ts`:
```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api'
};
```

## Project Structure
```
frontend/
├── src/
│   ├── app/
│   │   ├── core/
│   │   │   ├── guards/          # Route Guards
│   │   │   ├── interceptors/    # HTTP Interceptors
│   │   │   ├── models/          # TypeScript Models
│   │   │   └── services/        # API Services
│   │   ├── features/
│   │   │   ├── auth/            # Authentication Module
│   │   │   │   ├── login/
│   │   │   │   └── register/
│   │   │   └── dashboard/       # Dashboard Module
│   │   ├── app.component.ts
│   │   └── app.routes.ts
│   ├── environments/
│   ├── index.html
│   ├── main.ts
│   └── styles.css
├── angular.json
├── package.json
└── tsconfig.json
```

## Features

### Authentication
- **Login** - User authentication with JWT
- **Register** - New user registration with role selection
- **JWT Interceptor** - Automatic token attachment
- **Auth Guard** - Protected route access

### Role-Based Dashboards
- **Artist Dashboard** - Song management and rights tracking
- **Rights Holder Dashboard** - Royalty tracking
- **Organizer Dashboard** - Event creation and management
- **Admin Dashboard** - System-wide approvals and verification
- **Legal Dashboard** - Performance reports and royalty calculations

### Core Services
- `AuthService` - Authentication and user management
- `SongService` - Song CRUD operations
- `EventService` - Event management
- HTTP Interceptor for JWT token injection

## Development

### Start Development Server
```bash
npm start
# or
ng serve
```

Navigate to `http://localhost:4200/`

### Build for Production
```bash
npm run build
# or
ng build --configuration production
```

Build artifacts will be in the `dist/` directory.

### Running Tests
```bash
npm test
# or
ng test
```

## Routes

### Public Routes
- `/auth/login` - Login page
- `/auth/register` - Registration page

### Protected Routes (Requires Authentication)
- `/dashboard` - Role-based dashboard

## Styling

The application uses custom CSS with a modern design:
- Gradient backgrounds
- Card-based layouts
- Responsive design
- Form validation styles
- Button styles and states

## API Integration

All API calls go through the configured backend:
- Base URL: `http://localhost:8080/api`
- Authentication: JWT Bearer tokens
- CORS enabled for local development

### Example API Call
```typescript
this.songService.getAllSongs().subscribe({
  next: (songs) => console.log(songs),
  error: (error) => console.error(error)
});
```

## User Roles

The application supports five user roles:
1. **ARTIST** - Music creators
2. **RIGHTS_HOLDER** - Rights contributors
3. **ORGANIZER** - Event organizers
4. **ADMIN** - System administrators
5. **LEGAL** - Legal/compliance team

Each role has a customized dashboard with relevant features.

## Environment Variables

### Development
- `apiUrl`: Backend API endpoint
- `production`: false

### Production
- `apiUrl`: Production backend URL
- `production`: true

## Next Steps

To extend the application:
1. Implement song management components
2. Add event creation forms
3. Build performance report submission
4. Create royalty calculation interface
5. Add data visualization charts
6. Implement file upload for documents
7. Add real-time notifications
8. Build admin approval workflows

## Notes

- Uses Angular 17 standalone components (no NgModules)
- Implements functional route guards
- Uses HTTP interceptors for authentication
- Reactive forms for form handling
- Observable-based state management
