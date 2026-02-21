# Angular Frontend Setup Guide

## Quick Start

### 1. Install Dependencies

```bash
cd angular
npm install
```

### 2. Configure Backend URL (Optional)

If your backend runs on a different port, update `src/environments/environment.ts`:

```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:YOUR_PORT/api'  // Change 8084 to your port
};
```

### 3. Start Development Server

```bash
npm start
```

The application will be available at `http://localhost:4200/`

### 4. Login

Use one of these credentials:

- **Admin**: admin@library.com / admin123
- **Librarian**: librarian@library.com / lib123
- **Student**: Create a student first, then login with their email / student123

If login fails, click "Create default users" on the login page.

## Build for Production

```bash
npm run build
```

The production build will be in the `dist/angular/browser/` directory.

## Project Features

### Authentication
- JWT-based authentication
- Role-based access control (Admin, Librarian, Student)
- Automatic token injection via HTTP interceptor

### Components
- **Home**: Welcome page with two-way binding demo
- **Login**: User authentication
- **Books**: View and add books
- **Students**: CRUD operations for students
- **Borrows**: Borrow and return books
- **Admin Dashboard**: Statistics and borrower details
- **Librarian Speculation**: Mark books as reference-only
- **Student Dashboard**: Personal borrows and library pass

### Services
- **AuthService**: Authentication and user management
- **BookService**: Book operations
- **StudentService**: Student operations
- **BorrowService**: Borrow/return operations
- **AdminService**: Admin dashboard data

## Architecture

- **Standalone Components**: No NgModule required
- **Reactive Programming**: RxJS Observables
- **Type Safety**: TypeScript interfaces for all models
- **HTTP Interceptors**: Automatic JWT token handling
- **Routing**: Angular Router with lazy loading support

## Troubleshooting

### Cannot connect to backend

1. Ensure Spring Boot backend is running on port 8084
2. Check CORS settings in backend allow `http://localhost:4200`
3. Verify `environment.ts` has correct API URL

### Login fails

1. Click "Create default users" on login page
2. Check backend logs for errors
3. Verify database is running and configured

### Build errors

```bash
# Clear node_modules and reinstall
rm -rf node_modules package-lock.json
npm install

# Clear Angular cache
ng cache clean
```

## Development Tips

### Hot Reload
The dev server automatically reloads when you save files.

### Debugging
- Use browser DevTools (F12)
- Check Network tab for API calls
- Check Console for errors

### Code Style
- Follow Angular style guide
- Use TypeScript strict mode
- Keep components small and focused

## Next Steps

1. Customize the UI in `src/styles.css`
2. Add more features in new components
3. Implement guards for route protection
4. Add form validation
5. Implement error handling service
6. Add loading indicators
7. Implement pagination for large lists

## Support

For issues or questions, refer to:
- Angular Documentation: https://angular.dev
- Project Documentation: See `Final pro/` folder in parent directory
