# Quick Start Guide

Get the Angular Library Management System up and running in 3 steps.

## ✅ Navigation is Now Working!

**FIXED:** RouterLink has been properly imported. All navigation links are now functional!

## Prerequisites

- Node.js 18+ installed
- Backend API running on http://localhost:8084

## Installation & Run

```bash
# 1. Navigate to angular folder
cd angular

# 2. Install dependencies (if not already done)
npm install

# 3. Start development server
npm start
```

Open http://localhost:4200 in your browser.

## Default Login

- **Admin**: admin@library.com / admin123
- **Librarian**: librarian@library.com / lib123

If login fails, click "Create default users" on the login page.

## What's Included

- 8 feature components (Home, Login, Books, Students, Borrows, Admin Dashboard, Librarian Speculation, Student Dashboard)
- 5 API services with JWT authentication
- TypeScript models for type safety
- HTTP interceptor for automatic token injection
- Responsive UI with modern design
- Role-based navigation

## Next Steps

- Customize styles in `src/styles.css`
- Add new features in `src/app/components/`
- Configure API URL in `src/environments/environment.ts`
- Read full documentation in `README.md`

## Build for Production

```bash
npm run build
```

Output: `dist/angular/browser/`

## Need Help?

- Check `README.md` for full documentation
- See `SETUP.md` for detailed setup instructions
- Review `MIGRATION_NOTES.md` for AngularJS comparison
- Check `PROJECT_FILES.md` for file structure
