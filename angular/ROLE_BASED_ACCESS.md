# Role-Based Access Control Guide

Complete guide to role-based permissions and access control in the Library Management System.

## 🔐 Access Control Overview

The system implements strict role-based access control (RBAC) to ensure users can only perform actions appropriate to their role.

## 👥 User Roles

### 1. Admin
**Full System Access**
- Can do everything Librarians can do
- Access to admin dashboard with statistics
- View all borrower details
- System-wide oversight

### 2. Librarian
**Library Management**
- Add, edit, and delete students
- Add new books
- Manage book speculation (reference-only status)
- Create and process borrow records
- Return borrowed books
- View all students and books

### 3. Student
**Read-Only Personal Access**
- View borrowed books with due dates
- View library pass renewal date
- Browse books (read-only)
- View students list (read-only)
- View new arrivals
- **Cannot edit or delete anything**

## 📊 Permission Matrix

| Feature | Admin | Librarian | Student | Not Logged In |
|---------|-------|-----------|---------|---------------|
| **Students Management** |
| View students list | ✅ | ✅ | ✅ | ✅ |
| Add student | ✅ | ✅ | ❌ | ❌ |
| Edit student | ✅ | ✅ | ❌ | ❌ |
| Delete student | ✅ | ✅ | ❌ | ❌ |
| **Books Management** |
| View books | ✅ | ✅ | ✅ | ✅ |
| Add book | ✅ | ✅ | ❌ | ❌ |
| Edit book | ✅ | ✅ | ❌ | ❌ |
| Toggle speculation | ✅ | ✅ | ❌ | ❌ |
| **Borrow Management** |
| View all borrows | ✅ | ✅ | ✅ | ✅ |
| Create borrow | ✅ | ✅ | ❌ | ❌ |
| Return book | ✅ | ✅ | ❌ | ❌ |
| View my borrows | ❌ | ❌ | ✅ | ❌ |
| **Dashboard Access** |
| Admin dashboard | ✅ | ❌ | ❌ | ❌ |
| Librarian speculation | ✅ | ✅ | ❌ | ❌ |
| Student dashboard | ❌ | ❌ | ✅ | ❌ |

## 🎯 Detailed Access Rules

### Students Page

#### For Librarian/Admin:
```
✅ View all students
✅ Add new students
✅ Edit student details
✅ Delete students
✅ See "Actions" column with Edit/Delete buttons
```

#### For Students:
```
✅ View all students (read-only)
❌ Cannot add students
❌ Cannot edit students
❌ Cannot delete students
❌ No "Actions" column visible
ℹ️ Shows message: "Only Librarians and Admins can add, edit, or delete students"
```

### Student Dashboard

#### For Students Only:
```
✅ View borrowed books with:
   - Book title and ISBN
   - Borrow date
   - Due date
   - Return status
   - Days remaining
   - Overdue warnings

✅ View library pass information:
   - Student name
   - Pass renewal date
   - Renewal reminder

✅ View new arrivals:
   - Latest 10 books
   - Availability status

❌ Cannot edit any information
❌ Cannot return books themselves
❌ Cannot modify library pass date
```

### Books Page

#### For Librarian/Admin:
```
✅ View all books
✅ Add new books
✅ See all book details
✅ Add Book form visible
```

#### For Students:
```
✅ View all books (read-only)
❌ Cannot add books
❌ Cannot edit books
❌ No Add Book form visible
ℹ️ Shows message: "Only Librarians and Admins can add books"
```

### Borrows Page

#### For Librarian/Admin:
```
✅ View all borrow records
✅ Create new borrow records
✅ Return borrowed books
✅ See "Return" button for active borrows
✅ Borrow form visible
```

#### For Students:
```
✅ View all borrow records (read-only)
❌ Cannot create borrow records
❌ Cannot return books
❌ No "Return" button visible
❌ No Borrow form visible
ℹ️ Shows message: "Only Librarians and Admins can create borrow records and return books"
```

## 🛡️ Security Implementation

### Frontend Protection

#### Component-Level Guards
```typescript
// In StudentsComponent
canManageStudents(): boolean {
  return this.authService.isAdmin() || this.authService.isLibrarian();
}

// In BooksComponent
canManageBooks(): boolean {
  return this.authService.isAdmin() || this.authService.isLibrarian();
}

// In BorrowsComponent
canManageBorrows(): boolean {
  return this.authService.isAdmin() || this.authService.isLibrarian();
}

// Usage in template
<div *ngIf="canManageStudents()">
  <!-- Edit/Delete buttons -->
</div>
```

#### Method-Level Checks
```typescript
// Students
addStudent(): void {
  if (!this.canManageStudents()) {
    alert('Only Librarians and Admins can add students.');
    return;
  }
  // Proceed with add
}

// Books
addBook(): void {
  if (!this.canManageBooks()) {
    alert('Only Librarians and Admins can add books.');
    return;
  }
  // Proceed with add
}

// Borrows
borrowBook(): void {
  if (!this.canManageBorrows()) {
    alert('Only Librarians and Admins can create borrow records.');
    return;
  }
  // Proceed with borrow
}

returnBook(id: number): void {
  if (!this.canManageBorrows()) {
    alert('Only Librarians and Admins can return books.');
    return;
  }
  // Proceed with return
}
```

#### Template Conditionals
```html
<!-- Show only for authorized users -->
<button *ngIf="canManageStudents()" (click)="editStudent()">
  Edit
</button>

<form *ngIf="canManageBooks()" (ngSubmit)="addBook()">
  <!-- Add book form -->
</form>

<button *ngIf="!borrow.returned && canManageBorrows()" (click)="returnBook()">
  Return
</button>

<!-- Show message for unauthorized users -->
<div *ngIf="!canManageStudents()" class="alert">
  View Only: Only Librarians and Admins can manage students.
</div>

<div *ngIf="!canManageBooks()" class="alert">
  View Only: Only Librarians and Admins can add books.
</div>

<div *ngIf="!canManageBorrows()" class="alert">
  View Only: Only Librarians and Admins can create borrow records and return books.
</div>
```

### Backend Protection

The backend also validates permissions:
```
- JWT token validation
- Role-based endpoint protection
- Spring Security configuration
- 403 Forbidden for unauthorized access
```

## 📱 User Experience

### Visual Indicators

#### Access Restriction Messages
```
┌─────────────────────────────────────────────────────┐
│ ℹ️ View Only: Only Librarians and Admins can add,  │
│    edit, or delete students.                        │
└─────────────────────────────────────────────────────┘
```

#### Role Badges
```
Admin:      [ADMIN]      (Blue)
Librarian:  [LIBRARIAN]  (Purple)
Student:    [STUDENT]    (Green)
```

#### Status Badges (Student Dashboard)
```
✓ Returned    (Green)
📖 Active     (Orange)
⚠ Overdue     (Red)
⏰ Due Soon   (Yellow)
```

### Student Dashboard Features

#### Borrowed Books Display
```
┌──────────────────────────────────────────────────────────┐
│ Book Title    │ Due Date    │ Status      │ Days Left   │
├──────────────────────────────────────────────────────────┤
│ Clean Code    │ Feb 25, 26  │ ⏰ Due Soon │ 2 days left │
│ Design Patterns│ Feb 20, 26 │ ⚠ Overdue   │ 1 day overdue│
│ Refactoring   │ Mar 5, 26   │ 📖 Active   │ 12 days left│
└──────────────────────────────────────────────────────────┘
```

#### Library Pass Card
```
┌─────────────────────────────────────────────────────┐
│ 🎫 Library Pass Information                         │
├─────────────────────────────────────────────────────┤
│ Student Name:        John Doe                       │
│ Pass Renewal Date:   March 15, 2026                 │
│                                                      │
│ Note: Please renew your library pass before the     │
│       expiration date to continue borrowing books.  │
└─────────────────────────────────────────────────────┘
```

## 🔄 Access Control Flow

### Student Trying to Edit
```
1. Student logs in
2. Navigates to Students page
3. Sees student list (read-only)
4. No Edit/Delete buttons visible
5. Sees info message about view-only access
6. If tries to call edit method directly → Alert shown
```

### Student Trying to Add Book
```
1. Student logs in
2. Navigates to Books page
3. Sees books list (read-only)
4. No Add Book form visible
5. Sees info message: "Only Librarians and Admins can add books"
6. If tries to call addBook method directly → Alert shown
```

### Student Trying to Borrow/Return
```
1. Student logs in
2. Navigates to Borrows page
3. Sees borrow records (read-only)
4. No Borrow form visible
5. No Return buttons visible
6. Sees info message: "Only Librarians and Admins can create borrow records and return books"
7. If tries to call borrowBook/returnBook directly → Alert shown
```

### Librarian Managing Students
```
1. Librarian logs in
2. Navigates to Students page
3. Sees student list with Actions column
4. Can click Edit button
5. Edit form appears
6. Can update student details
7. Changes saved successfully
```

### Librarian Adding Books
```
1. Librarian logs in
2. Navigates to Books page
3. Sees Add Book form
4. Fills in book details
5. Clicks Add Book button
6. Book added successfully
7. Form resets for next entry
```

### Librarian Managing Borrows
```
1. Librarian logs in
2. Navigates to Borrows page
3. Sees Borrow form
4. Selects student and book
5. Clicks Borrow button
6. Borrow record created
7. Can click Return button on active borrows
8. Book returned successfully
```

### Student Viewing Dashboard
```
1. Student logs in
2. Automatically redirected to Student Dashboard
3. Sees welcome message with name
4. Views borrowed books with due dates
5. Checks library pass renewal date
6. Browses new arrivals
7. All information is read-only
8. No edit/delete options available
```

## 🎨 UI Differences by Role

### Students Page - Librarian View
```
┌─────────────────────────────────────────────────────────┐
│ Students                                                 │
├─────────────────────────────────────────────────────────┤
│ [Add Student Form]                                       │
│                                                          │
│ ID │ Name  │ Email │ Student ID │ Dept │ Actions       │
│ 1  │ John  │ j@... │ STU001     │ CS   │ [Edit][Delete]│
│ 2  │ Jane  │ ja... │ STU002     │ EE   │ [Edit][Delete]│
└─────────────────────────────────────────────────────────┘
```

### Students Page - Student View
```
┌─────────────────────────────────────────────────────────┐
│ Students                                                 │
├─────────────────────────────────────────────────────────┤
│ ℹ️ View Only: Only Librarians and Admins can add,      │
│    edit, or delete students.                            │
│                                                          │
│ ID │ Name  │ Email │ Student ID │ Department           │
│ 1  │ John  │ j@... │ STU001     │ Computer Science     │
│ 2  │ Jane  │ ja... │ STU002     │ Electrical Eng       │
└─────────────────────────────────────────────────────────┘
```

### Books Page - Librarian View
```
┌─────────────────────────────────────────────────────────┐
│ Books                                                    │
├─────────────────────────────────────────────────────────┤
│ [Add Book Form: Title | Author | ISBN | Category] [Add] │
│                                                          │
│ ID │ Title │ Author │ ISBN │ Category │ Available      │
│ 1  │ Book1 │ Auth1  │ 123  │ Fiction  │ Yes            │
└─────────────────────────────────────────────────────────┘
```

### Books Page - Student View
```
┌─────────────────────────────────────────────────────────┐
│ Books                                                    │
├─────────────────────────────────────────────────────────┤
│ ℹ️ View Only: Only Librarians and Admins can add books.│
│                                                          │
│ ID │ Title │ Author │ ISBN │ Category │ Available      │
│ 1  │ Book1 │ Auth1  │ 123  │ Fiction  │ Yes            │
└─────────────────────────────────────────────────────────┘
```

### Borrows Page - Librarian View
```
┌─────────────────────────────────────────────────────────┐
│ Borrow Books                                             │
├─────────────────────────────────────────────────────────┤
│ [Student ▼] [Book ▼] [Borrow]                           │
│                                                          │
│ Borrow Records                                           │
│ ID │ Student │ Book │ Borrow │ Due │ Returned │ Actions│
│ 1  │ John    │ Bk1  │ Feb 15 │ 25  │ No       │[Return]│
└─────────────────────────────────────────────────────────┘
```

### Borrows Page - Student View
```
┌─────────────────────────────────────────────────────────┐
│ Borrow Books                                             │
├─────────────────────────────────────────────────────────┤
│ ℹ️ View Only: Only Librarians and Admins can create    │
│    borrow records and return books.                     │
│                                                          │
│ Borrow Records                                           │
│ ID │ Student │ Book │ Borrow │ Due │ Returned │ Actions│
│ 1  │ John    │ Bk1  │ Feb 15 │ 25  │ No       │   -    │
└─────────────────────────────────────────────────────────┘
```

## 🧪 Testing Access Control

### Test Cases

#### Test 1: Student Cannot Edit
```
1. Login as student
2. Navigate to Students page
3. Verify: No Add Student form visible
4. Verify: No Edit/Delete buttons in table
5. Verify: Info message displayed
6. Result: ✅ Pass
```

#### Test 2: Librarian Can Edit
```
1. Login as librarian
2. Navigate to Students page
3. Verify: Add Student form visible
4. Verify: Edit/Delete buttons present
5. Click Edit on a student
6. Verify: Edit form appears
7. Update student details
8. Verify: Changes saved
9. Result: ✅ Pass
```

#### Test 3: Student Dashboard Access
```
1. Login as student
2. Verify: Redirected to /student/dashboard
3. Verify: Borrowed books displayed
4. Verify: Library pass info shown
5. Verify: New arrivals visible
6. Verify: No edit options available
7. Result: ✅ Pass
```

#### Test 4: Admin Full Access
```
1. Login as admin
2. Navigate to Students page
3. Verify: Can add students
4. Verify: Can edit students
5. Verify: Can delete students
6. Navigate to Books page
7. Verify: Can add books
8. Navigate to Borrows page
9. Verify: Can create borrows
10. Verify: Can return books
11. Navigate to Admin Dashboard
12. Verify: Dashboard accessible
13. Navigate to Speculation
14. Verify: Can toggle speculation
15. Result: ✅ Pass
```

#### Test 5: Student Cannot Add Books
```
1. Login as student
2. Navigate to Books page
3. Verify: No Add Book form visible
4. Verify: Info message displayed
5. Result: ✅ Pass
```

#### Test 6: Student Cannot Manage Borrows
```
1. Login as student
2. Navigate to Borrows page
3. Verify: No Borrow form visible
4. Verify: No Return buttons visible
5. Verify: Info message displayed
6. Result: ✅ Pass
```

## 📝 Implementation Checklist

- [x] AuthService has role checking methods
- [x] Students component checks permissions
- [x] Students template hides unauthorized actions
- [x] Books component checks permissions
- [x] Books template hides Add form for students
- [x] Borrows component checks permissions
- [x] Borrows template hides Borrow form for students
- [x] Borrows template hides Return buttons for students
- [x] Student dashboard is read-only
- [x] Student dashboard shows due dates
- [x] Student dashboard shows library pass
- [x] Visual indicators for access restrictions
- [x] Alert messages for unauthorized actions
- [x] Backend validates permissions (existing)
- [x] Role badges in navigation
- [x] Footer shows current role

## 🔮 Future Enhancements

Potential improvements:
1. **Fine-grained permissions** - Custom permission sets
2. **Audit logging** - Track who did what
3. **Permission groups** - Group permissions together
4. **Temporary access** - Time-limited permissions
5. **Multi-role users** - Users with multiple roles
6. **Permission inheritance** - Role hierarchies

## 🎉 Summary

The system now has complete role-based access control across all components:

✅ **Students Component** - Read-only for students, full CRUD for Librarian/Admin  
✅ **Books Component** - Read-only for students, add capability for Librarian/Admin  
✅ **Borrows Component** - Read-only for students, full management for Librarian/Admin  
✅ **Student Dashboard** - Personal read-only view with due dates and library pass  
✅ **Visual indicators** - Clear info messages about access restrictions  
✅ **Security** - Both frontend and backend validation  
✅ **User-friendly** - Appropriate features for each role  
✅ **Consistent UX** - Same pattern across all components  

**Complete role-based access control is now implemented and working!** 🔐
