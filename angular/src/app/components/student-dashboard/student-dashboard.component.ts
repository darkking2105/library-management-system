import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { StudentService } from '../../services/student.service';
import { BookService } from '../../services/book.service';
import { Book } from '../../models/book.model';

@Component({
  selector: 'app-student-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './student-dashboard.component.html',
  styleUrls: ['./student-dashboard.component.css']
})
export class StudentDashboardComponent implements OnInit {
  myBorrows: any[] = [];
  passInfo: any = null;
  passError = '';
  newArrivals: Book[] = [];
  apiError = '';

  constructor(
    private studentService: StudentService,
    private bookService: BookService
  ) {}

  ngOnInit(): void {
    this.loadStudentData();
  }

  loadStudentData(): void {
    // Load borrowed books
    this.studentService.getMyBorrows().subscribe({
      next: (data) => {
        this.myBorrows = data;
        this.apiError = '';
      },
      error: (e) => {
        this.apiError = e.status === 403 ? 'Student only.' : 'Failed to load borrows.';
      }
    });

    // Load library pass info
    this.studentService.getMyPass().subscribe({
      next: (data) => {
        this.passInfo = data;
      },
      error: () => {
        this.passError = 'Could not load pass info.';
      }
    });

    // Load new arrivals
    this.bookService.getNewArrivals().subscribe({
      next: (data) => {
        this.newArrivals = data;
      }
    });
  }

  // Calculate days remaining until due date
  getDaysRemaining(borrow: any): string {
    if (!borrow.dueDate || borrow.returned) return '-';
    
    const dueDate = new Date(borrow.dueDate);
    const today = new Date();
    const diffTime = dueDate.getTime() - today.getTime();
    const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
    
    if (diffDays < 0) {
      return `${Math.abs(diffDays)} days overdue`;
    } else if (diffDays === 0) {
      return 'Due today';
    } else if (diffDays === 1) {
      return '1 day left';
    } else {
      return `${diffDays} days left`;
    }
  }

  // Check if book is overdue
  isOverdue(borrow: any): boolean {
    if (!borrow.dueDate || borrow.returned) return false;
    
    const dueDate = new Date(borrow.dueDate);
    const today = new Date();
    return dueDate < today;
  }

  // Check if book is due soon (within 3 days)
  isDueSoon(borrow: any): boolean {
    if (!borrow.dueDate || borrow.returned) return false;
    
    const dueDate = new Date(borrow.dueDate);
    const today = new Date();
    const diffTime = dueDate.getTime() - today.getTime();
    const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
    
    return diffDays >= 0 && diffDays <= 3;
  }
}
