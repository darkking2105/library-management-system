# Navigation & Functionality Guide

Complete guide to all features and navigation in the Library Management System Angular frontend.

## Table of Contents
1. [Authentication](#authentication)
2. [Navigation Structure](#navigation-structure)
3. [Features by Role](#features-by-role)
4. [Page-by-Page Guide](#page-by-page-guide)

---

## Authentication

### Login Page (`/login`)
**Route:** `/login`  
**Access:** Public (no authentication required)

**Features:**
- Email and password input fields
- Login button with loading state
- Error messages for failed login attempts
- "Create default users" button to seed database
- Demo credentials displayed on page

**API Endpoints:**
- `POST /api/auth/login` - Authenticate user
- `POST /api/auth/seed` - Create default users

**Credentials:**
- **Admin:** admin@library.com / admin123
- **Librarian:** librarian@library.com / lib123
- **Student:** [email from Students page] / student123

**Navigation After Login:**
- Admin → `/admin/dashboard`
- Librarian → `/librarian/speculation`
- Student → `/student/dashboard`
- Other → `/` (home)

---

## Navigation Structure

### Header Navigation
The header shows different links based on user role:

**Always Visible:**
- Home (`/`)
- Books (`/books`)
- Students (`/students`)
- Borrow (`/borrows`)

**Role-Based Links:**
- **Admin only:** Admin (`/admin/dashboard`)
- **Librarian & Admin:** Speculation (`/librarian/speculation`)
- **Student only:** My books (`/student/dashboard`)

**Authentication Links:**
- **Not logged in:** Login (`/login`)
- **Logged in:** Logout (clears token and redirects to home)

---

## Features by Role

### Admin Features
**Full Access to All Features:**
1. View admin dashboard with statistics
2. View all books (read-only on books page)
3. Add new books
4. View all students
5. Add, edit, and delete students
6. View all borrow records
7. Create new borrow records
8. Return borrowed books
9. Mark books as reference-only (via Speculation page)

### Librarian Features
**Library Management:**
1. View all books
2. Add new books
3. Mark books as "reference only" (speculation)
4. View all students
5. Add, edit, and delete students
6. View all borrow records
7. Create new borrow records
8. Return borrowed books

### Student Features
**Personal Library Access:**
1. View personal borrowed books with due dates
2. Check library pass renewal date
3. Browse new arrivals (latest 10 books)
4. View all books (read-only)

---

## Page-by-Page Guide

### 1. Home Page (`/`)
**Route:** `/`  
**Access:** Public

**Features:**
- Welcome message
- Two-way data binding demonstration
- Input field that updates in real-time

**Purpose:** Landing page and Angular two-way binding demo

---

### 2. Books Page (`/books`)
**Route:** `/books`  
**Access:** Public (viewing), Authenticated (adding)

**Features:**
- **View Books:** List all books in a table
  - Columns: ID, Title, Author, ISBN, Category, Available, Reference Only
- **Add Book:** Form to add new books
  - Fields: Title, Author, ISBN, Category (dropdown)
  - Categories: Fiction, Non-Fiction, Science, History

**API Endpoints:**
- `GET /api/books` - List all books
- `POST /api/books` - Add new book

**Table Columns:**
- ID
- Title
- Author
- ISBN
- Category
- Available (Yes/No)
- Reference Only (Yes/No)

---

### 3. Students Page (`/students`)
**Route:** `/students`  
**Access:** Public (viewing), Authenticated (CRUD operations)

**Features:**
- **View Students:** List all students in a table
- **Add Student:** Form to add new students
  - Fields: Name, Email, Student ID, Department
  - Auto-creates login credentials (email / student123)
- **Edit Student:** Inline edit form
  - Click "Edit" button to show edit form
  - Update any field
  - Click "Update" to save or "Cancel" to discard
- **Delete Student:** Remove student from system
  - Confirmation dialog before deletion

**API Endpoints:**
- `GET /api/students` - List all students
- `GET /api/students/{id}` - Get single student
- `POST /api/students` - Add new student
- `PUT /api/students/{id}` - Update student
- `DELETE /api/students/{id}` - Delete student

**Table Columns:**
- ID
- Name
- Email
- Student ID
- Department
- Actions (Edit, Delete buttons)

**Important Notes:**
- When a student is added, they can login with their email and password "student123"
- Deleting a student removes their login access

---

### 4. Borrow Page (`/borrows`)
**Route:** `/borrows`  
**Access:** Public (viewing), Authenticated (borrowing/returning)

**Features:**
- **Borrow Book:** Form to create borrow record
  - Select student from dropdown
  - Select book by ISBN from dropdown
  - Shows success message with due date
  - Error handling for invalid selections
- **View Borrow Records:** List all borrow records
  - Shows student name, book title, dates, status
- **Return Book:** Button to mark book as returned
  - Only shows for unreturned books

**API Endpoints:**
- `GET /api/books` - Get available books
- `GET /api/students` - Get students list
- `GET /api/borrows` - List all borrow records
- `POST /api/borrows` - Create borrow record
- `PUT /api/borrows/{id}/return` - Return book

**Table Columns:**
- ID
- Student (name or ID)
- Book (title or ISBN)
- Borrow Date
- Due Date
- Returned (Yes/No)
- Actions (Return button if not returned)

**Business Rules:**
- Books marked as "reference only" cannot be borrowed
- Students have a maximum borrow limit (3 books)
- Due date is automatically calculated (typically 14 days)

---

### 5. Admin Dashboard (`/admin/dashboard`)
**Route:** `/admin/dashboard`  
**Access:** Admin only (role-based)

**Features:**
- **Statistics:**
  - Total books count
  - Total borrow records count
- **Borrower Details Table:**
  - Complete list of all borrow records
  - Detailed information about each borrow

**API Endpoints:**
- `GET /api/admin/dashboard` - Get dashboard data

**Table Columns:**
- Borrow ID
- Borrower Name
- Borrower Email
- Student ID
- Book Title
- ISBN
- Borrow Date
- Due Date
- Returned (Yes/No)

**Purpose:** 
- Overview of library operations
- Monitor all borrowing activity
- Track overdue books
- Identify active borrowers

---

### 6. Librarian Speculation (`/librarian/speculation`)
**Route:** `/librarian/speculation`  
**Access:** Librarian and Admin only

**Features:**
- **View All Books:** Complete list with reference status
- **Toggle Reference Status:** 
  - Mark books as "Keep in Library" (reference only)
  - Mark books as "Allow Borrow" (normal circulation)
- **Purpose:** Manage which books can be borrowed vs. reference-only

**API Endpoints:**
- `GET /api/books` - List all books
- `PUT /api/librarian/books/{id}/speculation` - Update reference status

**Table Columns:**
- ID
- Title
- Author
- ISBN
- Reference Only (Yes/No)
- Actions (Toggle button)

**Button Labels:**
- "Keep in Library" - Makes book reference-only (cannot be borrowed)
- "Allow Borrow" - Makes book available for borrowing

**Use Cases:**
- Rare or valuable books that should stay in library
- Reference materials (encyclopedias, dictionaries)
- Books in high demand that need to be available for all

---

### 7. Student Dashboard (`/student/dashboard`)
**Route:** `/student/dashboard`  
**Access:** Student only (role-based)

**Features:**

#### My Borrows Section
- **View Personal Borrows:** List of books currently borrowed
- **Due Date Tracking:** See when books need to be returned
- **Return Status:** Check if books are returned

**Table Columns:**
- Book (title or ISBN)
- Borrow Date
- Due Date
- Returned (Yes/No)

#### Library Pass Section
- **Student Name:** Display student's full name
- **Renewal Date:** Library pass expiration/renewal date
- Shows "Not set" if no renewal date configured

#### New Arrivals Section
- **Latest Books:** 10 most recently added books
- **Browse Catalog:** See what's new in the library

**Table Columns:**
- Title
- Author
- ISBN
- Category

**API Endpoints:**
- `GET /api/students/me/borrows` - Get student's borrow records
- `GET /api/students/me/pass` - Get library pass info
- `GET /api/books/new-arrivals` - Get latest 10 books

**Purpose:**
- Personal library account management
- Track borrowed books and due dates
- Discover new books
- Check library pass status

---

## API Integration Summary

### Authentication Endpoints
| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/auth/check` | Health check | Public |
| POST | `/api/auth/seed` | Create default users | Public |
| POST | `/api/auth/login` | User login | Public |

### Book Endpoints
| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/books` | List all books | Public |
| GET | `/api/books/new-arrivals` | Latest 10 books | Public |
| POST | `/api/books` | Add new book | Authenticated |

### Student Endpoints
| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/students` | List all students | Public |
| GET | `/api/students/{id}` | Get student by ID | Public |
| POST | `/api/students` | Add new student | Authenticated |
| PUT | `/api/students/{id}` | Update student | Authenticated |
| DELETE | `/api/students/{id}` | Delete student | Authenticated |

### Borrow Endpoints
| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/borrows` | List all borrows | Public |
| POST | `/api/borrows` | Create borrow | Authenticated |
| PUT | `/api/borrows/{id}/return` | Return book | Authenticated |

### Admin Endpoints
| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/admin/dashboard` | Dashboard data | Admin only |

### Librarian Endpoints
| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| PUT | `/api/librarian/books/{id}/speculation` | Toggle reference status | Librarian/Admin |

### Student Personal Endpoints
| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| GET | `/api/students/me/borrows` | My borrow records | Student only |
| GET | `/api/students/me/pass` | My library pass | Student only |

---

## Navigation Flow Examples

### Example 1: Admin Workflow
1. Login as admin → Redirected to `/admin/dashboard`
2. View statistics and borrower details
3. Navigate to `/books` → Add new books
4. Navigate to `/students` → Add/edit/delete students
5. Navigate to `/borrows` → Create borrow records
6. Navigate to `/librarian/speculation` → Mark books as reference-only
7. Logout → Redirected to `/`

### Example 2: Librarian Workflow
1. Login as librarian → Redirected to `/librarian/speculation`
2. Mark important books as "Keep in Library"
3. Navigate to `/books` → Add new arrivals
4. Navigate to `/students` → Register new students
5. Navigate to `/borrows` → Process book checkouts and returns
6. Logout → Redirected to `/`

### Example 3: Student Workflow
1. Login as student → Redirected to `/student/dashboard`
2. View "My Borrows" section → Check due dates
3. View "Library Pass" section → Check renewal date
4. View "New Arrivals" section → Browse latest books
5. Navigate to `/books` → Browse all available books
6. Logout → Redirected to `/`

---

## Error Handling

### Common Error Messages
- **"Backend not reachable"** - Spring Boot server is not running
- **"Invalid email or password"** - Login credentials incorrect
- **"Admin only"** - Trying to access admin page without admin role
- **"Librarian only"** - Trying to access librarian page without proper role
- **"Student only"** - Trying to access student page without student role
- **"Could not add/update/delete"** - Operation failed, check backend logs

### Troubleshooting
1. Ensure backend is running on http://localhost:8084
2. Check browser console for detailed error messages
3. Verify JWT token is being sent (check Network tab)
4. Confirm user has correct role for the page
5. Check backend logs for server-side errors

---

## Security Features

### JWT Authentication
- Token stored in localStorage
- Automatically included in all API requests via HTTP interceptor
- Token contains user role and reference ID
- Logout clears token from storage

### Role-Based Access Control
- Navigation links show/hide based on user role
- Backend validates role on protected endpoints
- Unauthorized access returns 403 Forbidden

### Protected Routes
- Admin dashboard - Admin only
- Librarian speculation - Librarian and Admin
- Student dashboard - Student only
- All other pages - Public viewing, authenticated for modifications

---

## Best Practices

### For Admins
1. Regularly check dashboard for overdue books
2. Monitor borrower details for patterns
3. Use speculation feature to protect valuable books
4. Keep student records up to date

### For Librarians
1. Mark reference books immediately upon acquisition
2. Process returns promptly to update availability
3. Add new books with complete information
4. Verify student information before creating accounts

### For Students
1. Check due dates regularly to avoid late returns
2. Keep library pass information current
3. Browse new arrivals for latest additions
4. Return books on time to maintain good standing

---

## Future Enhancements

Potential features to add:
1. Search and filter functionality
2. Pagination for large lists
3. Book reservations/holds
4. Email notifications for due dates
5. Fine calculation for overdue books
6. Book reviews and ratings
7. Reading history
8. Export reports (CSV, PDF)
9. Advanced search with multiple criteria
10. Book cover images
