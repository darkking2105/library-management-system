import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { BookService } from '../../services/book.service';
import { AuthService } from '../../services/auth.service';
import { Book } from '../../models/book.model';

@Component({
  selector: 'app-books',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './books.component.html',
  styleUrls: ['./books.component.css']
})
export class BooksComponent implements OnInit {
  books: Book[] = [];
  newBook: Book = { title: '', author: '', isbn: '', category: 'Fiction' };
  apiError = '';

  constructor(
    private bookService: BookService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.loadBooks();
  }

  loadBooks(): void {
    this.bookService.getBooks().subscribe({
      next: (data) => {
        this.books = data;
        this.apiError = '';
      },
      error: () => {
        this.apiError = 'Backend not reachable. Start Spring Boot.';
      }
    });
  }

  addBook(): void {
    if (!this.canManageBooks()) {
      alert('Only Librarians and Admins can add books.');
      return;
    }

    this.bookService.addBook(this.newBook).subscribe({
      next: () => {
        this.loadBooks();
        this.newBook = { title: '', author: '', isbn: '', category: 'Fiction' };
      },
      error: () => {
        alert('Could not add book. Is the backend running?');
      }
    });
  }

  canManageBooks(): boolean {
    return this.authService.isAdmin() || this.authService.isLibrarian();
  }
}
