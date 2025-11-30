# Frontend Setup Guide

## Student Tracker Pro - Frontend

This is a React.js frontend application built with Vite, Tailwind CSS, and React Router for the Student Tracker Pro backend system.

## Prerequisites

- Node.js (v16 or higher)
- npm or yarn package manager
- Backend server running on `http://localhost:8080`

## Installation Steps

### 1. Navigate to Frontend Directory

```bash
cd frontend
```

### 2. Install Dependencies

```bash
npm install
```

This will install all required dependencies including:
- React and React DOM
- React Router DOM
- Axios (for API calls)
- Recharts (for charts and graphs)
- Tailwind CSS
- Vite (build tool)

### 3. Configure Backend URL (if needed)

The default backend URL is set to `http://localhost:8080`. If your backend runs on a different port or URL, update the `API_BASE_URL` in `src/services/api.js`:

```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

### 4. Start Development Server

```bash
npm run dev
```

The application will start on `http://localhost:3000`

### 5. Build for Production

```bash
npm run build
```

The production build will be created in the `dist` directory.

### 6. Preview Production Build

```bash
npm run preview
```

## Project Structure

```
frontend/
├── src/
│   ├── components/          # Reusable components
│   │   ├── Layout.jsx       # Main layout with navigation
│   │   └── ProtectedRoute.jsx # Route protection component
│   ├── context/             # React Context providers
│   │   └── AuthContext.jsx  # Authentication context
│   ├── pages/               # Page components
│   │   ├── Login.jsx        # Login page
│   │   ├── Register.jsx     # Student registration
│   │   ├── StudentDashboard.jsx
│   │   ├── StudentProfile.jsx
│   │   ├── TeacherStudents.jsx
│   │   ├── TeacherStudentPerformance.jsx
│   │   ├── TeacherAttendance.jsx
│   │   ├── TeacherMarks.jsx
│   │   ├── AdminDashboard.jsx
│   │   ├── AdminAttendance.jsx
│   │   ├── AdminMarks.jsx
│   │   ├── AdminPerformance.jsx
│   │   └── Unauthorized.jsx
│   ├── services/            # API services
│   │   └── api.js           # Axios configuration and API calls
│   ├── App.jsx              # Main app component with routing
│   ├── main.jsx             # Entry point
│   └── style.css            # Global styles with Tailwind
├── index.html
├── package.json
├── vite.config.js
├── tailwind.config.js
└── postcss.config.js
```

## Features

### Authentication
- Student registration with course selection
- Login for all roles (Student, Teacher, Admin)
- JWT token-based authentication
- Protected routes based on user roles
- Frontend logout functionality

### Student Features
- Dashboard with attendance, marks, and performance graphs
- Profile management (update email, username, address, phone)
- View attendance records
- View marks by subject
- View overall performance

### Teacher Features
- View all students
- Add attendance records
- Add/Update/Delete marks
- View individual student performance
- Generate and email performance reports

### Admin Features
- View attendance summaries by subject with graphs
- View marks summaries by subject with graphs
- View overall performance of all students
- Dashboard with comprehensive analytics

### Validation
- Regex validation for all form inputs:
  - Name: Alphabetic, 3-50 characters
  - Email: Valid email format
  - Password: 8+ chars with uppercase, lowercase, and number
  - Roll Number: Alphanumeric, 4-20 characters
  - Phone: 10 digits
  - Address: Max 255 characters

### Responsive Design
- Mobile-first approach
- Responsive layouts for all screen sizes
- Tailwind CSS for styling

## Default Routes

- `/login` - Login page
- `/register` - Student registration
- `/student/dashboard` - Student dashboard
- `/student/profile` - Student profile management
- `/teacher/students` - Teacher student list
- `/teacher/attendance` - Add attendance
- `/teacher/marks` - Manage marks
- `/admin/dashboard` - Admin dashboard
- `/admin/attendance` - Attendance management
- `/admin/marks` - Marks management
- `/admin/performance` - Overall performance

## Troubleshooting

### Backend Connection Issues
- Ensure the backend server is running on `http://localhost:8080`
- Check CORS configuration in backend
- Verify API endpoints match backend routes

### Authentication Issues
- Clear browser localStorage if experiencing token issues
- Check browser console for error messages
- Verify JWT token is being stored correctly

### Build Issues
- Delete `node_modules` and `package-lock.json`, then run `npm install` again
- Ensure Node.js version is 16 or higher

## Development Notes

- The frontend handles logout by clearing localStorage and redirecting to login
- All API calls include JWT token in Authorization header automatically
- Protected routes check user role before allowing access
- Charts are rendered using Recharts library
- All forms include client-side validation matching backend validation rules

