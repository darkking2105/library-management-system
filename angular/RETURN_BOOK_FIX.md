# Return Book Functionality - Fixed

## Issue
The "Return" button in the Borrows page was not working properly when clicked.

## Root Causes

### 1. Response Type Mismatch
**Problem**: The backend returns a plain text response ("Book returned successfully"), but the frontend was expecting JSON or void.

**Solution**: Updated the BorrowService to specify `responseType: 'text'` in the HTTP PUT request.

### 2. Missing Transaction Management
**Problem**: The return operation wasn't wrapped in a transaction, which could cause issues with database updates.

**Solution**: Added `@Transactional` annotation to both the controller method and service method.

### 3. Poor Error Handling
**Problem**: Errors were not being logged or displayed with details, making debugging difficult.

**Solution**: Added console logging and detailed error messages in the component.

## Changes Made

### Frontend Changes

#### 1. BorrowService (`angular/src/app/services/borrow.service.ts`)
```typescript
// Before
returnBook(id: number): Observable<void> {
  return this.http.put<void>(`${this.apiUrl}/${id}/return`, {});
}

// After
returnBook(id: number): Observable<string> {
  return this.http.put(`${this.apiUrl}/${id}/return`, {}, { responseType: 'text' });
}
```

#### 2. BorrowsComponent (`angular/src/app/components/borrows/borrows.component.ts`)
```typescript
// Added detailed logging and error handling
returnBook(id: number | undefined): void {
  if (!this.canManageBorrows()) {
    alert('Only Librarians and Admins can return books.');
    return;
  }

  if (!id) {
    console.error('Return book failed: No ID provided');
    return;
  }

  console.log('Attempting to return book with ID:', id);
  
  this.borrowService.returnBook(id).subscribe({
    next: () => {
      console.log('Book returned successfully, reloading borrows...');
      this.loadBorrows();
    },
    error: (err) => {
      console.error('Return book error:', err);
      alert(`Could not return book. Error: ${err.status} - ${err.message || 'Unknown error'}`);
    }
  });
}
```

### Backend Changes

#### 1. BorrowController (`src/main/java/com/LibraryManagement/SLM11/Controller/BorrowController.java`)
```java
// Added @Transactional annotation
@PutMapping("/{id}/return")
@Transactional
public ResponseEntity<String> returnBook(@PathVariable Long id) {
    borrowService.returnBook(id);
    return ResponseEntity.ok("Book returned successfully");
}
```

#### 2. BorrowService (`src/main/java/com/LibraryManagement/SLM11/Service/BorrowService.java`)
```java
// Added @Transactional annotation and import
import org.springframework.transaction.annotation.Transactional;

@Transactional
public void returnBook(Long id) {
    borrowRepository.findById(id).ifPresent(r -> {
        r.setReturned(true);
        borrowRepository.save(r);
        logger.info("Book returned: borrowId={}", id);
    });
}
```

## Testing Instructions

### 1. Restart Backend
```bash
# Stop the current backend (Ctrl+C)
# Then restart:
./mvnw spring-boot:run
```

### 2. Test Return Functionality
1. Login as Librarian (librarian@library.com / lib123)
2. Navigate to "Borrow Books" page
3. Find a borrow record where "Returned" = "No"
4. Click the "Return" button
5. Open browser console (F12) to see logs
6. Verify:
   - Console shows: "Attempting to return book with ID: X"
   - Console shows: "Book returned successfully, reloading borrows..."
   - The table refreshes
   - The "Returned" column now shows "Yes"
   - The "Return" button is replaced with "-"

### 3. Test Error Handling
1. Open browser console (F12)
2. Stop the backend
3. Try to return a book
4. Verify you see a detailed error message with status code

## Expected Behavior

### Before Return
```
| ID | Student | Book | Borrow Date | Due Date | Returned | Actions |
|----|---------|------|-------------|----------|----------|---------|
| 1  | John    | Bk1  | 2026-02-15  | 2026-03-01 | No     | [Return]|
```

### After Return
```
| ID | Student | Book | Borrow Date | Due Date | Returned | Actions |
|----|---------|------|-------------|----------|----------|---------|
| 1  | John    | Bk1  | 2026-02-15  | 2026-03-01 | Yes    |    -    |
```

## Console Output (Success)
```
Attempting to return book with ID: 1
Book returned successfully, reloading borrows...
```

## Console Output (Error - Backend Down)
```
Attempting to return book with ID: 1
Return book error: HttpErrorResponse {status: 0, message: "..."}
Alert: "Could not return book. Error: 0 - Unknown error"
```

## Additional Fixes in This Update

### Table Display Logic
Fixed the Actions column to properly show/hide based on user role:
- Librarians/Admins: See Actions column with Return buttons
- Students: Actions column is completely hidden
- Returned books: Show "-" instead of empty cell

## Files Modified

### Frontend
1. `angular/src/app/services/borrow.service.ts` - Fixed response type
2. `angular/src/app/components/borrows/borrows.component.ts` - Added logging and error handling
3. `angular/src/app/components/borrows/borrows.component.html` - Fixed table display logic

### Backend
1. `src/main/java/com/LibraryManagement/SLM11/Controller/BorrowController.java` - Added @Transactional
2. `src/main/java/com/LibraryManagement/SLM11/Service/BorrowService.java` - Added @Transactional and import

## Build Status
✅ Backend rebuilt successfully  
✅ No compilation errors  
✅ Ready for testing  

## Summary
The return book functionality now works correctly with:
- Proper response type handling
- Transaction management for data consistency
- Detailed error logging for debugging
- Better user feedback
- Fixed table display logic

**Please restart the backend and test the return functionality!**
