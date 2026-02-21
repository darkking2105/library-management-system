# Library Management System - Angular Frontend

This is a modern Angular frontend for the Library Management System, built with Angular 21+ and TypeScript.

## Features

- **JWT Authentication** - Login with role-based access (Admin, Librarian, Student)
- **Books Management** - View and add books
- **Students Management** - CRUD operations for students
- **Borrow/Return** - Manage book borrowing and returns
- **Admin Dashboard** - View statistics and borrower details
- **Librarian Speculation** - Mark books as reference-only
- **Student Dashboard** - View personal borrows, library pass, and new arrivals
- **Responsive Design** - Clean, modern UI with custom styling

## Technology Stack

- Angular 21+
- TypeScript
- RxJS
- Standalone Components
- Angular Router
- HttpClient with Interceptors
- FormsModule for two-way data binding

## Prerequisites

- Node.js 18+ and npm
- Angular CLI (`npm install -g @angular/cli`)
- Backend API running on `http://localhost:8084`

## Installation

```bash
cd angular
npm install
```

## Configuration

The API URL is configured in `src/environments/environment.ts`:

```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8084/api'
};
```

Update this if your backend runs on a different port.

## Running the Application

### Development Server

```bash
npm start
```

or

```bash
ng serve
```

Navigate to `http://localhost:4200/`. The application will automatically reload if you change any source files.

### Build

```bash
ng build
```

The build artifacts will be stored in the `dist/` directory.

### Production Build

```bash
ng build --configuration production
```

## Project Structure

```
angular/
├── src/
│   ├── app/
│   │   ├── components/          # UI Components
│   │   │   ├── home/
│   │   │   ├── login/
│   │   │   ├── books/
│   │   │   ├── students/
│   │   │   ├── borrows/
│   │   │   ├── admin-dashboard/
│   │   │   ├── librarian-speculation/
│   │   │   └── student-dashboard/
│   │   ├── services/            # API Services
│   │   │   ├── auth.service.ts
│   │   │   ├── book.service.ts
│   │   │   ├── student.service.ts
│   │   │   ├── borrow.service.ts
│   │   │   └── admin.service.ts
│   │   ├── models/              # TypeScript Interfaces
│   │   │   ├── auth.model.ts
│   │   │   ├── book.model.ts
│   │   │   ├── student.model.ts
│   │   │   └── borrow.model.ts
│   │   ├── interceptors/        # HTTP Interceptors
│   │   │   └── auth.interceptor.ts
│   │   ├── app.ts               # Root Component
│   │   ├── app.html             # Root Template
│   │   ├── app.routes.ts        # Route Configuration
│   │   └── app.config.ts        # App Configuration
│   ├── environments/            # Environment Config
│   ├── styles.css               # Global Styles
│   └── index.html               # HTML Entry Point
├── angular.json                 # Angular CLI Config
├── package.json                 # Dependencies
└── tsconfig.json                # TypeScript Config
```

## Default Login Credentials

- **Admin**: admin@library.com / admin123
- **Librarian**: librarian@library.com / lib123
- **Student**: Add a student via the Students page, then login with their email / student123

If login fails, click "Create default users" on the login page to seed the database.

## Features by Role

### Admin
- View dashboard with total books and borrow statistics
- View detailed borrower information
- Access all features

### Librarian
- Mark books as "reference only" (speculation)
- Manage books and students
- View borrow records

### Student
- View personal borrowed books with due dates
- Check library pass renewal date
- Browse new arrivals

## API Endpoints

The frontend communicates with the following backend endpoints:

- `POST /api/auth/login` - User authentication
- `POST /api/auth/seed` - Create default users
- `GET /api/books` - List all books
- `POST /api/books` - Add new book
- `GET /api/books/new-arrivals` - Get latest books
- `GET /api/students` - List all students
- `POST /api/students` - Add new student
- `DELETE /api/students/{id}` - Delete student
- `GET /api/borrows` - List borrow records
- `POST /api/borrows` - Borrow a book
- `PUT /api/borrows/{id}/return` - Return a book
- `GET /api/admin/dashboard` - Admin dashboard data
- `PUT /api/librarian/books/{id}/speculation` - Update book speculation status
- `GET /api/students/me/borrows` - Student's borrows
- `GET /api/students/me/pass` - Student's library pass info

## Development Notes

- All components are standalone (no NgModule required)
- HTTP interceptor automatically adds JWT token to requests
- Services use RxJS Observables for async operations
- Two-way data binding with FormsModule
- Role-based navigation visibility
- Clean, modern UI with CSS variables

## Troubleshooting

### Backend Connection Issues

If you see "Backend not reachable" errors:

1. Ensure the Spring Boot backend is running on port 8084
2. Check CORS configuration in the backend allows `http://localhost:4200`
3. Verify the API URL in `src/environments/environment.ts`

### Login Issues

1. Click "Create default users" on the login page
2. Ensure the database is properly configured
3. Check browser console for error messages

## License

This project is part of the Library Management System.


## 📚 Complete Documentation

This project includes comprehensive documentation:

- **[QUICK_START.md](QUICK_START.md)** - Get started in 3 steps ⚡
- **[NAVIGATION_GUIDE.md](NAVIGATION_GUIDE.md)** - Complete navigation and functionality guide 🗺️
- **[FEATURES_CHECKLIST.md](FEATURES_CHECKLIST.md)** - All 115 implemented features (100% complete) ✅
- **[SETUP.md](SETUP.md)** - Detailed setup and installation guide 🔧
- **[MIGRATION_NOTES.md](MIGRATION_NOTES.md)** - AngularJS to Angular comparison 🔄
- **[PROJECT_FILES.md](PROJECT_FILES.md)** - File structure and architecture 📁

## 🔗 External Resources

- [Angular Documentation](https://angular.dev)
- [Backend API Reference](../Final%20pro/API_REFERENCE.md)
- [Backend Documentation](../Final%20pro/DOCUMENTATION.md)
- [Backend Setup Guide](../Final%20pro/SETUP_AND_RUN.md)
