# 🚀 START HERE - Angular Library Management System

## Quick Start (3 Steps)

### Step 1: Ensure Backend is Running
Make sure your Spring Boot backend is running on **http://localhost:8084**

```bash
# In the project root (where pom.xml is)
.\mvnw.cmd spring-boot:run
```

### Step 2: Start Angular Frontend
```bash
# Navigate to angular folder
cd angular

# Start development server
npm start
```

### Step 3: Open Browser
Open **http://localhost:4200** in your browser

---

## 🔐 Login Credentials

### Admin
- **Email:** admin@library.com
- **Password:** admin123
- **Access:** Full system access, admin dashboard

### Librarian
- **Email:** librarian@library.com
- **Password:** lib123
- **Access:** Manage books, students, speculation

### Student
- **Email:** [Create student first via Students page]
- **Password:** student123
- **Access:** Personal dashboard, view books

---

## ✅ Navigation is Now Working!

The top navigation bar includes:

### Dynamic User-Based Navigation
- **Shows different options based on logged-in user**
- **Displays user role badge** (color-coded: Admin=Blue, Librarian=Purple, Student=Green)
- **Shows user email** in navigation
- **Icons for better UX** (🏠 Home, 📖 Books, etc.)
- **Real-time updates** when logging in/out

### Always Visible
- **Home** - Welcome page
- **Books** - View and add books
- **Students** - Manage students (CRUD)
- **Borrow** - Borrow and return books

### Role-Based (Shows after login)
- **Admin** - Admin dashboard (Admin only)
- **Speculation** - Manage reference books (Librarian/Admin)
- **My books** - Personal dashboard (Student only)
- **Login/Logout** - Authentication

---

## 🐛 Troubleshooting

### Navigation Links Not Working?
✅ **FIXED!** RouterLink is now properly imported in app.ts

### Backend Not Reachable?
1. Check if Spring Boot is running on port 8084
2. Visit http://localhost:8084/api/auth/check
3. If not working, start backend with `.\mvnw.cmd spring-boot:run`

### Login Fails?
1. Click "Create default users" on login page
2. Try again with admin@library.com / admin123

### Port Already in Use?
```bash
# Change port in package.json or run:
ng serve --port 4201
```

---

## 📱 What You Can Do

### After Login as Admin:
1. View admin dashboard with statistics
2. Add new books
3. Add/edit/delete students
4. Create borrow records
5. Mark books as reference-only

### After Login as Librarian:
1. Manage book speculation (reference-only)
2. Add new books
3. Manage students
4. Process borrows and returns

### After Login as Student:
1. View your borrowed books
2. Check due dates
3. See library pass renewal date
4. Browse new arrivals

---

## 🎯 Key Features Working

✅ Navigation with RouterLink  
✅ Login with JWT authentication  
✅ Role-based access control  
✅ Books management  
✅ Students CRUD (Create, Read, Update, Delete)  
✅ Borrow/Return functionality  
✅ Admin dashboard  
✅ Librarian speculation  
✅ Student personal dashboard  

---

## 📚 Need More Help?

- **Quick Start:** [QUICK_START.md](QUICK_START.md)
- **Complete Guide:** [NAVIGATION_GUIDE.md](NAVIGATION_GUIDE.md)
- **All Features:** [FEATURES_CHECKLIST.md](FEATURES_CHECKLIST.md)
- **Setup Details:** [SETUP.md](SETUP.md)

---

## 🎉 You're All Set!

The Angular application is now fully functional with:
- ✅ Working navigation
- ✅ All components loaded
- ✅ API integration
- ✅ Authentication
- ✅ Role-based features

**Enjoy using the Library Management System!** 📚
