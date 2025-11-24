# 🚀 MusicGuard Setup Guide

## Complete Setup Instructions

This guide will help you set up and run the complete MusicGuard Music Rights Management System.

---

## 📋 Prerequisites Checklist

Before starting, ensure you have:

- [ ] **Java 17 or higher** - [Download Here](https://adoptium.net/)
- [ ] **Maven 3.6+** - [Download Here](https://maven.apache.org/download.cgi)
- [ ] **Node.js 18+** - [Download Here](https://nodejs.org/)
- [ ] **Angular CLI 17** - Install via: `npm install -g @angular/cli@17`
- [ ] **PostgreSQL** or **Supabase Account** - [Supabase](https://supabase.com/)
- [ ] **Git** - [Download Here](https://git-scm.com/)
- [ ] A code editor (VS Code, IntelliJ IDEA, etc.)

---

## 🗄️ Step 1: Database Setup (Supabase)

### Create Supabase Project

1. Go to [supabase.com](https://supabase.com/) and create a free account
2. Click **"New Project"**
3. Fill in:
   - Project Name: `musicguard`
   - Database Password: (save this!)
   - Region: Choose closest to Sri Lanka
4. Wait for project to initialize (~2 minutes)

### Get Database Connection Details

1. In Supabase Dashboard, go to **Settings** → **Database**
2. Copy the **Connection String** (URI format)
3. It looks like: `postgresql://postgres:[YOUR-PASSWORD]@db.xxx.supabase.co:5432/postgres`

---

## 🔧 Step 2: Backend Configuration

### Navigate to Backend Directory
```bash
cd backend
```

### Update Database Configuration

Open `src/main/resources/application.properties` and update:

```properties
# Update these lines with your Supabase details
spring.datasource.url=jdbc:postgresql://db.YOUR_PROJECT_REF.supabase.co:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=YOUR_DATABASE_PASSWORD
```

### Update JWT Secret

Generate a secure JWT secret (minimum 256 bits):
```bash
# You can use this online: https://www.allkeysgenerator.com/Random/Security-Encryption-Key-Generator.aspx
# Or use openssl:
openssl rand -base64 64
```

Update in `application.properties`:
```properties
jwt.secret=YOUR_GENERATED_SECRET_KEY_HERE
```

### Build and Run Backend

```bash
# Clean and build
mvn clean install

# Run the application
mvn spring-boot:run
```

**Expected Output:**
```
Started MusicGuardApplication in X.XXX seconds
```

Backend is now running at: **http://localhost:8080**

### Test Backend

Open your browser or Postman and test:
```
GET http://localhost:8080/api/songs/approved
```

You should get an empty array `[]` (this is correct for a new system).

---

## 🎨 Step 3: Frontend Setup

### Navigate to Frontend Directory
```bash
cd ../frontend
```

### Install Dependencies
```bash
npm install
```

This will install Angular 17 and all required packages (~2-3 minutes).

### Verify Configuration

Check `src/environments/environment.ts`:
```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api'  // Should match backend URL
};
```

### Start Frontend Development Server
```bash
npm start
# OR
ng serve
```

**Expected Output:**
```
** Angular Live Development Server is listening on localhost:4200 **
✔ Compiled successfully.
```

Frontend is now running at: **http://localhost:4200**

---

## 🧪 Step 4: Test the Complete System

### Test Registration

1. Open browser: `http://localhost:4200`
2. You should see the Login page
3. Click **"Register here"**
4. Fill in the registration form:
   - **Name:** Test Admin
   - **Email:** admin@test.com
   - **Password:** password123
   - **Role:** ADMIN
5. Click **Register**
6. You should be redirected to the Dashboard

### Test Login

1. Logout from the dashboard
2. Go to Login page
3. Enter:
   - **Email:** admin@test.com
   - **Password:** password123
4. Click **Login**
5. You should see the Admin Dashboard

### Register Different Roles

Create test accounts for each role:

**Artist:**
- Name: John Artist
- Email: artist@test.com
- Password: password123
- Role: ARTIST
- Stage Name: JohnMusic

**Organizer:**
- Name: Event Organizer
- Email: organizer@test.com
- Password: password123
- Role: ORGANIZER

**Rights Holder:**
- Name: Rights Manager
- Email: rights@test.com
- Password: password123
- Role: RIGHTS_HOLDER

**Legal:**
- Name: Legal Team
- Email: legal@test.com
- Password: password123
- Role: LEGAL

---

## 📊 Step 5: Verify Database

### Check Supabase Tables

1. Go to your Supabase project
2. Click **"Table Editor"**
3. You should see tables created automatically:
   - users
   - artists
   - songs
   - song_rights
   - events
   - event_songs
   - performance_reports
   - royalties

4. Click on **users** table - you should see your registered users

---

## 🎯 Common Issues & Solutions

### Backend Won't Start

**Error:** `Cannot connect to database`
- **Solution:** Check Supabase connection string in `application.properties`
- Verify database password is correct
- Ensure Supabase project is running

**Error:** `Port 8080 already in use`
- **Solution:** Change port in `application.properties`:
```properties
server.port=8081
```
Don't forget to update frontend `environment.ts` accordingly.

### Frontend Won't Start

**Error:** `ng: command not found`
- **Solution:** Install Angular CLI globally:
```bash
npm install -g @angular/cli@17
```

**Error:** `Cannot find module '@angular/core'`
- **Solution:** Delete `node_modules` and reinstall:
```bash
rm -rf node_modules
npm install
```

### CORS Errors

**Error:** `Access to XMLHttpRequest has been blocked by CORS policy`
- **Solution:** Verify `SecurityConfig.java` has correct CORS configuration
- Check Angular is running on `http://localhost:4200`

### JWT Token Issues

**Error:** `401 Unauthorized`
- **Solution:** 
  - Clear browser localStorage
  - Re-login
  - Check JWT secret matches in `application.properties`

---

## 🔐 Security Notes

### Before Production Deployment:

1. **Change JWT Secret**
   - Generate a strong, unique secret
   - Never commit secrets to version control

2. **Update Database Password**
   - Use a strong password
   - Enable SSL for database connections

3. **Configure CORS**
   - Update allowed origins to your production domain
   - Remove `http://localhost:4200` in production

4. **Environment Variables**
   - Use environment variables for sensitive data
   - Never hardcode credentials

---

## 📱 Next Steps

### Extend the Application

1. **Add Song Management UI**
   - Create song listing component
   - Add song creation form
   - Implement song approval workflow

2. **Event Management**
   - Event creation wizard
   - Setlist builder
   - Event calendar view

3. **Performance Reports**
   - Upload report form
   - Violation dashboard
   - Admin verification interface

4. **Royalty System**
   - Calculation dashboard
   - Payment tracking
   - Contributor reports

5. **Advanced Features**
   - File upload for song metadata
   - Email notifications
   - Real-time updates with WebSockets
   - Data visualization charts

---

## 📚 Additional Resources

### Documentation
- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Angular Docs](https://angular.io/docs)
- [Supabase Docs](https://supabase.com/docs)
- [JWT.io](https://jwt.io/) - Understand JWT tokens

### Code Structure
- Backend README: `backend/README.md`
- Frontend README: `frontend/README.md`
- Main README: `README.md`

### API Testing
- Use Postman to test API endpoints
- Import collection from backend README examples
- Test authentication flow

---

## ✅ Setup Complete!

You now have a fully functional Music Rights Management System with:

- ✅ Spring Boot backend with JWT authentication
- ✅ Angular 17 frontend with role-based UI
- ✅ PostgreSQL database on Supabase
- ✅ Complete entity relationships
- ✅ RESTful API endpoints
- ✅ Secure authentication system
- ✅ Role-based access control
- ✅ Clean architecture with separation of concerns

### Running Both Services

**Terminal 1 (Backend):**
```bash
cd backend
mvn spring-boot:run
```

**Terminal 2 (Frontend):**
```bash
cd frontend
npm start
```

**Access Application:**
- Frontend: http://localhost:4200
- Backend API: http://localhost:8080/api
- Database: Supabase Dashboard

---

## 🎉 Happy Coding!

Your MusicGuard system is ready for development. Start building features, add more functionality, and customize it for your needs!
