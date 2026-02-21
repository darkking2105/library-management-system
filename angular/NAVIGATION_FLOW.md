# Navigation Flow Diagram

Visual guide to understand how navigation works in the Angular Library Management System.

## 🗺️ Application Structure

```
┌─────────────────────────────────────────────────────────────┐
│                    HEADER NAVIGATION                         │
│  [Logo] [Home] [Books] [Students] [Borrow] [Role-Based]    │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                    MAIN CONTENT AREA                         │
│                   <router-outlet>                            │
│              (Components render here)                        │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                        FOOTER                                │
│         Library Management — Angular + Spring Boot          │
└─────────────────────────────────────────────────────────────┘
```

## 🔄 Navigation Flow

### Initial Load (Not Logged In)

```
User Opens App (http://localhost:4200)
         │
         ▼
    Home Page (/)
         │
         ├─► Click "Home" ──────► Home Component
         ├─► Click "Books" ─────► Books Component (view only)
         ├─► Click "Students" ──► Students Component (view only)
         ├─► Click "Borrow" ────► Borrows Component (view only)
         └─► Click "Login" ─────► Login Component
                                        │
                                        ▼
                                  Enter Credentials
                                        │
                                        ▼
                                   POST /api/auth/login
                                        │
                    ┌───────────────────┼───────────────────┐
                    │                   │                   │
                    ▼                   ▼                   ▼
                 ADMIN              LIBRARIAN           STUDENT
```

### After Login - Admin Flow

```
Admin Login Success
         │
         ▼
Admin Dashboard (/admin/dashboard)
         │
         ├─► View Statistics (Total Books, Total Borrows)
         ├─► View Borrower Details Table
         │
         ├─► Click "Books" ──────────► Add/View Books
         ├─► Click "Students" ───────► Add/Edit/Delete Students
         ├─► Click "Borrow" ─────────► Create/Return Borrows
         ├─► Click "Speculation" ────► Toggle Reference-Only Books
         └─► Click "Logout" ─────────► Clear Token → Home Page
```

### After Login - Librarian Flow

```
Librarian Login Success
         │
         ▼
Speculation Page (/librarian/speculation)
         │
         ├─► Toggle "Keep in Library" / "Allow Borrow"
         │
         ├─► Click "Books" ──────────► Add/View Books
         ├─► Click "Students" ───────► Add/Edit/Delete Students
         ├─► Click "Borrow" ─────────► Create/Return Borrows
         └─► Click "Logout" ─────────► Clear Token → Home Page
```

### After Login - Student Flow

```
Student Login Success
         │
         ▼
Student Dashboard (/student/dashboard)
         │
         ├─► View "My Borrows" (with due dates)
         ├─► View "Library Pass" (renewal date)
         ├─► View "New Arrivals" (latest 10 books)
         │
         ├─► Click "Home" ───────────► Home Page
         ├─► Click "Books" ──────────► View Books (read-only)
         ├─► Click "Students" ───────► View Students (read-only)
         ├─► Click "Borrow" ─────────► View Borrows (read-only)
         └─► Click "Logout" ─────────► Clear Token → Home Page
```

## 🔐 Role-Based Navigation Visibility

### Navigation Links by Role

```
┌──────────────┬───────┬────────────┬─────────┬─────────────┐
│ Link         │ Admin │ Librarian  │ Student │ Not Logged  │
├──────────────┼───────┼────────────┼─────────┼─────────────┤
│ Home         │   ✓   │     ✓      │    ✓    │      ✓      │
│ Books        │   ✓   │     ✓      │    ✓    │      ✓      │
│ Students     │   ✓   │     ✓      │    ✓    │      ✓      │
│ Borrow       │   ✓   │     ✓      │    ✓    │      ✓      │
│ Admin        │   ✓   │     ✗      │    ✗    │      ✗      │
│ Speculation  │   ✓   │     ✓      │    ✗    │      ✗      │
│ My books     │   ✗   │     ✗      │    ✓    │      ✗      │
│ Login        │   ✗   │     ✗      │    ✗    │      ✓      │
│ Logout       │   ✓   │     ✓      │    ✓    │      ✗      │
└──────────────┴───────┴────────────┴─────────┴─────────────┘
```

## 🎯 Component Routing

### Route Configuration

```typescript
Route: '/'                        → HomeComponent
Route: '/login'                   → LoginComponent
Route: '/books'                   → BooksComponent
Route: '/students'                → StudentsComponent
Route: '/borrows'                 → BorrowsComponent
Route: '/admin/dashboard'         → AdminDashboardComponent
Route: '/librarian/speculation'   → LibrarianSpeculationComponent
Route: '/student/dashboard'       → StudentDashboardComponent
Route: '**' (any other)           → Redirect to '/'
```

## 🔄 Data Flow

### API Integration Flow

```
Component
    │
    ├─► Calls Service Method
    │        │
    │        ▼
    │   Service (BookService, StudentService, etc.)
    │        │
    │        ├─► HTTP Request
    │        │        │
    │        │        ▼
    │        │   HTTP Interceptor
    │        │        │
    │        │        ├─► Add JWT Token (if exists)
    │        │        │
    │        │        ▼
    │        │   Backend API (http://localhost:8084/api/...)
    │        │        │
    │        │        ▼
    │        │   Spring Boot Controller
    │        │        │
    │        │        ▼
    │        │   Response (JSON)
    │        │
    │        ▼
    │   Observable<Data>
    │
    ▼
Component Updates View
```

## 🔒 Authentication Flow

### Login Process

```
1. User enters credentials on Login Page
         │
         ▼
2. LoginComponent calls AuthService.login()
         │
         ▼
3. POST /api/auth/login
         │
         ▼
4. Backend validates credentials
         │
         ├─► Success: Returns JWT token + role + referenceId
         │        │
         │        ▼
         │   5. AuthService stores in localStorage
         │        │
         │        ▼
         │   6. Router navigates based on role
         │        │
         │        ├─► Admin → /admin/dashboard
         │        ├─► Librarian → /librarian/speculation
         │        └─► Student → /student/dashboard
         │
         └─► Failure: Show error message
```

### Subsequent Requests

```
Component makes API call
         │
         ▼
HTTP Interceptor intercepts request
         │
         ▼
Retrieves token from localStorage
         │
         ▼
Adds "Authorization: Bearer <token>" header
         │
         ▼
Request sent to backend
         │
         ▼
Backend validates JWT token
         │
         ├─► Valid: Process request
         └─► Invalid: Return 401/403
```

## 🎨 Active Route Highlighting

### How It Works

```
1. Router emits NavigationEnd event
         │
         ▼
2. App component listens to event
         │
         ▼
3. Updates currentPath property
         │
         ▼
4. isActive(path) method checks if path matches
         │
         ▼
5. [class.active] binding adds 'active' class
         │
         ▼
6. CSS styles the active link
```

### CSS Active State

```css
.nav-link.active {
  color: var(--primary);
  background: rgba(44, 95, 77, 0.12);
}
```

## 📱 Responsive Navigation

### Desktop View (> 768px)

```
┌────────────────────────────────────────────────────────┐
│ [Logo] [Home] [Books] [Students] [Borrow] [Login]     │
└────────────────────────────────────────────────────────┘
```

### Mobile View (< 768px)

```
┌──────────────┐
│ [Logo]    ☰  │  ← Hamburger menu (future enhancement)
└──────────────┘
```

## 🔧 Technical Implementation

### Key Files

```
app.html
  │
  ├─► Contains navigation structure
  ├─► Uses routerLink directive
  ├─► Uses *ngIf for role-based visibility
  └─► Uses [class.active] for highlighting

app.ts
  │
  ├─► Imports RouterLink, RouterOutlet
  ├─► Listens to NavigationEnd events
  ├─► Implements isActive() method
  └─► Implements logout() method

app.routes.ts
  │
  └─► Defines all route configurations

app.config.ts
  │
  ├─► Provides Router
  ├─► Provides HttpClient
  └─► Registers HTTP Interceptor
```

## 🎯 Navigation Best Practices

### Do's ✅
- Use `routerLink` for internal navigation
- Use `[class.active]` for active state
- Use `*ngIf` for role-based visibility
- Listen to `NavigationEnd` for route changes
- Use `Router.navigate()` for programmatic navigation

### Don'ts ❌
- Don't use `href` for internal links (causes page reload)
- Don't hardcode role checks in templates
- Don't forget to import RouterLink
- Don't mix hash routing with path routing

## 🚀 Navigation Performance

### Optimization Techniques

1. **Lazy Loading** (Future Enhancement)
   ```typescript
   {
     path: 'admin',
     loadChildren: () => import('./admin/admin.routes')
   }
   ```

2. **Preloading Strategy**
   ```typescript
   provideRouter(routes, withPreloading(PreloadAllModules))
   ```

3. **Route Reuse Strategy**
   - Angular reuses components by default
   - Improves navigation performance

## 📊 Navigation Analytics

### Track Navigation Events

```typescript
router.events.pipe(
  filter(event => event instanceof NavigationEnd)
).subscribe((event: NavigationEnd) => {
  console.log('Navigated to:', event.url);
  // Send to analytics service
});
```

## 🎉 Summary

The navigation system is now fully functional with:

✅ RouterLink properly imported  
✅ All routes configured  
✅ Role-based visibility  
✅ Active route highlighting  
✅ Programmatic navigation  
✅ JWT authentication integration  
✅ Clean URL structure  
✅ Responsive design ready  

**Navigation is working perfectly!** 🎯
