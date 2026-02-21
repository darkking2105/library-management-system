# User-Based Navigation Guide

The navigation now dynamically shows options based on the logged-in user's role with visual indicators.

## 🎨 New Features

### 1. Role-Based Navigation
Navigation links now show/hide automatically based on user role

### 2. User Information Display
- Shows current role badge (color-coded)
- Shows user email
- Visual role indicators

### 3. Icons for Better UX
- 🏠 Home
- 📖 Books
- 👥 Students
- 📚 Borrow
- 📊 Dashboard (Admin)
- 🔖 Speculation (Librarian)
- 📋 My Books (Student)
- 🔐 Login
- 🚪 Logout

### 4. Footer Status
Shows "Logged in as [ROLE]" in footer

## 📱 Navigation by User Role

### Not Logged In
```
┌─────────────────────────────────────────────────────────┐
│ 📚 Library                                               │
│ 🏠 Home | 📖 Books | 👥 Students | 📚 Borrow | 🔐 Login │
└─────────────────────────────────────────────────────────┘
```

### Admin User
```
┌──────────────────────────────────────────────────────────────────────────┐
│ 📚 Library                                                                │
│ 🏠 Home | 📖 Books | 👥 Students | 📚 Borrow | 📊 Dashboard |            │
│ 🔖 Speculation | [ADMIN] admin@library.com | 🚪 Logout                   │
└──────────────────────────────────────────────────────────────────────────┘
```

### Librarian User
```
┌──────────────────────────────────────────────────────────────────────────┐
│ 📚 Library                                                                │
│ 🏠 Home | 📖 Books | 👥 Students | 📚 Borrow | 🔖 Speculation |          │
│ [LIBRARIAN] librarian@library.com | 🚪 Logout                            │
└──────────────────────────────────────────────────────────────────────────┘
```

### Student User
```
┌──────────────────────────────────────────────────────────────────────────┐
│ 📚 Library                                                                │
│ 🏠 Home | 📖 Books | 👥 Students | 📚 Borrow | 📋 My Books |             │
│ [STUDENT] student@example.com | 🚪 Logout                                │
└──────────────────────────────────────────────────────────────────────────┘
```

## 🎨 Role Badge Colors

### Admin Badge
- **Background:** Light Blue (#e3f2fd)
- **Text:** Dark Blue (#1565c0)
- **Label:** ADMIN

### Librarian Badge
- **Background:** Light Purple (#f3e5f5)
- **Text:** Dark Purple (#6a1b9a)
- **Label:** LIBRARIAN

### Student Badge
- **Background:** Light Green (#e8f5e9)
- **Text:** Dark Green (#2e7d32)
- **Label:** STUDENT

## 🔄 Dynamic Updates

### Login Flow
```
1. User not logged in
   → Shows: Home, Books, Students, Borrow, Login

2. User logs in as Admin
   → Navigation updates immediately
   → Shows: Home, Books, Students, Borrow, Dashboard, Speculation
   → Displays: [ADMIN] admin@library.com | Logout

3. User logs out
   → Navigation updates immediately
   → Returns to: Home, Books, Students, Borrow, Login
```

### Role Change Detection
The navigation uses RxJS observables to detect role changes:
```typescript
authService.role$.subscribe(role => {
  this.currentRole = role;
  this.isLoggedIn = !!role;
  // Navigation updates automatically
});
```

## 🎯 Navigation Logic

### Component Methods

```typescript
// Check if user is admin
isAdmin(): boolean {
  return this.currentRole === 'ADMIN';
}

// Check if user is librarian
isLibrarian(): boolean {
  return this.currentRole === 'LIBRARIAN';
}

// Check if user is student
isStudent(): boolean {
  return this.currentRole === 'STUDENT';
}

// Check if user can access speculation
canAccessSpeculation(): boolean {
  return this.isAdmin() || this.isLibrarian();
}
```

### Template Usage

```html
<!-- Show only for Admin -->
<a *ngIf="isAdmin()">Dashboard</a>

<!-- Show for Admin and Librarian -->
<a *ngIf="canAccessSpeculation()">Speculation</a>

<!-- Show only for Student -->
<a *ngIf="isStudent()">My Books</a>

<!-- Show when not logged in -->
<a *ngIf="!isLoggedIn">Login</a>

<!-- Show when logged in -->
<div *ngIf="isLoggedIn">
  <span>{{ currentRole }}</span>
  <span>{{ userEmail }}</span>
  <a (click)="logout()">Logout</a>
</div>
```

## 📊 Visibility Matrix

| Navigation Item | Not Logged In | Admin | Librarian | Student |
|----------------|---------------|-------|-----------|---------|
| 🏠 Home        | ✅            | ✅    | ✅        | ✅      |
| 📖 Books       | ✅            | ✅    | ✅        | ✅      |
| 👥 Students    | ✅            | ✅    | ✅        | ✅      |
| 📚 Borrow      | ✅            | ✅    | ✅        | ✅      |
| 📊 Dashboard   | ❌            | ✅    | ❌        | ❌      |
| 🔖 Speculation | ❌            | ✅    | ✅        | ❌      |
| 📋 My Books    | ❌            | ❌    | ❌        | ✅      |
| 🔐 Login       | ✅            | ❌    | ❌        | ❌      |
| User Info      | ❌            | ✅    | ✅        | ✅      |
| 🚪 Logout      | ❌            | ✅    | ✅        | ✅      |

## 🎨 Responsive Design

### Desktop (> 1024px)
- Full navigation with all labels
- User email visible
- Role badge with full text

### Tablet (768px - 1024px)
- Navigation with labels
- User email hidden
- Role badge visible

### Mobile (< 768px)
- Compact navigation
- Icons with short labels
- User info on separate row
- Stacked layout

## 🔧 Technical Implementation

### AuthService Updates
```typescript
// Observable streams for reactive updates
public token$ = this.tokenSubject.asObservable();
public role$ = this.roleSubject.asObservable();

// Helper methods
isAdmin(): boolean { return this.getRole() === 'ADMIN'; }
isLibrarian(): boolean { return this.getRole() === 'LIBRARIAN'; }
isStudent(): boolean { return this.getRole() === 'STUDENT'; }
getEmail(): string | null { return localStorage.getItem('email'); }
```

### App Component Updates
```typescript
ngOnInit(): void {
  // Subscribe to role changes for reactive navigation
  this.authService.role$.subscribe(role => {
    this.currentRole = role;
    this.isLoggedIn = !!role;
    this.userEmail = this.authService.getEmail();
  });
}
```

## 🎯 Benefits

### 1. Better User Experience
- Clear indication of current user
- Role-specific navigation
- No confusion about available features

### 2. Security
- Only shows accessible features
- Backend still validates permissions
- Frontend matches backend authorization

### 3. Professional Look
- Color-coded role badges
- Clean, modern design
- Intuitive icons

### 4. Responsive
- Works on all screen sizes
- Adapts to mobile devices
- Touch-friendly

## 🚀 Usage Examples

### Example 1: Admin Login
```
1. Open app → See Login button
2. Login as admin@library.com
3. Navigation updates to show:
   - Dashboard (admin only)
   - Speculation (admin + librarian)
   - User badge: [ADMIN] admin@library.com
4. Footer shows: "Logged in as ADMIN"
```

### Example 2: Student Login
```
1. Open app → See Login button
2. Login as student
3. Navigation updates to show:
   - My Books (student only)
   - User badge: [STUDENT] student@example.com
4. Footer shows: "Logged in as STUDENT"
5. Dashboard and Speculation hidden
```

### Example 3: Logout
```
1. Click Logout button
2. Navigation updates immediately
3. Shows: Home, Books, Students, Borrow, Login
4. User info disappears
5. Footer shows default message
```

## 📝 Customization

### Change Badge Colors
Edit `app.css`:
```css
.user-role.admin {
  background: #your-color;
  color: #your-text-color;
}
```

### Change Icons
Edit `app.html`:
```html
<span class="nav-icon">🆕</span> Your Label
```

### Add New Role
1. Add role check in `app.ts`:
```typescript
isNewRole(): boolean {
  return this.currentRole === 'NEW_ROLE';
}
```

2. Add navigation item in `app.html`:
```html
<a *ngIf="isNewRole()">New Feature</a>
```

3. Add badge style in `app.css`:
```css
.user-role.newrole {
  background: #color;
  color: #text-color;
}
```

## ✅ Testing Checklist

- [ ] Login as Admin → See Dashboard + Speculation
- [ ] Login as Librarian → See Speculation (no Dashboard)
- [ ] Login as Student → See My Books (no Dashboard/Speculation)
- [ ] Logout → Navigation resets to public view
- [ ] Role badge shows correct color
- [ ] User email displays correctly
- [ ] Footer shows login status
- [ ] Responsive on mobile
- [ ] Icons display correctly
- [ ] Active route highlighting works

## 🎉 Summary

The navigation is now:
- ✅ User-aware and dynamic
- ✅ Role-based with visual indicators
- ✅ Shows user information
- ✅ Color-coded badges
- ✅ Icon-enhanced
- ✅ Responsive design
- ✅ Professional appearance
- ✅ Real-time updates

**Navigation now perfectly adapts to each user!** 🎯
