import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { BorrowService } from '../../services/borrow.service';
import { BookService } from '../../services/book.service';
import { StudentService } from '../../services/student.service';
import { AuthService } from '../../services/auth.service';
import { BorrowRecord, BorrowRequest } from '../../models/borrow.model';
import { Book } from '../../models/book.model';
import { Student } from '../../models/student.model';

@Component({
  selector: 'app-borrows',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './borrows.component.html',
  styleUrls: ['./borrows.component.css']
})
export class BorrowsComponent implements OnInit {
  books: Book[] = [];
  students: Student[] = [];
  borrows: BorrowRecord[] = [];
  borrowForm: BorrowRequest = { studentId: 0, isbn: '' };
  borrowMessage = '';
  borrowSuccess = false;
  apiError = '';

  constructor(
    private borrowService: BorrowService,
    private bookService: BookService,
    private studentService: StudentService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.loadAll();
  }

  loadAll(): void {
    this.bookService.getBooks().subscribe({
      next: (data) => this.books = data,
      error: () => this.apiError = 'Backend not reachable.'
    });

    this.studentService.getStudents().subscribe({
      next: (data) => this.students = data,
      error: () => this.apiError = 'Backend not reachable.'
    });

    this.loadBorrows();
  }

  loadBorrows(): void {
    this.borrowService.getBorrows().subscribe({
      next: (data) => {
        this.borrows = data;
        this.apiError = '';
      },
      error: () => this.apiError = 'Backend not reachable.'
    });
  }

  borrowBook(): void {
    if (!this.canManageBorrows()) {
      alert('Only Librarians and Admins can create borrow records.');
      return;
    }

    if (!this.borrowForm.studentId || !this.borrowForm.isbn) return;

    this.borrowMessage = '';
    this.borrowService.borrowBook(this.borrowForm).subscribe({
      next: (res) => {
        this.borrowSuccess = true;
        this.borrowMessage = `Book borrowed successfully. Due: ${res.dueDate || ''}`;
        this.borrowForm = { studentId: 0, isbn: '' };
        this.loadAll();
      },
      error: (err) => {
        this.borrowSuccess = false;
        this.borrowMessage = err.status === 400 
          ? 'Invalid student or book. Check that both exist.' 
          : 'Could not borrow. Is the backend running?';
      }
    });
  }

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

  canManageBorrows(): boolean {
    return this.authService.isAdmin() || this.authService.isLibrarian();
  }
}
