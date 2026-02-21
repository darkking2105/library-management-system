import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { BookService } from '../../services/book.service';
import { Book } from '../../models/book.model';

@Component({
  selector: 'app-librarian-speculation',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './librarian-speculation.component.html',
  styleUrls: ['./librarian-speculation.component.css']
})
export class LibrarianSpeculationComponent implements OnInit {
  books: Book[] = [];
  apiError = '';

  constructor(private bookService: BookService) {}

  ngOnInit(): void {
    this.loadBooks();
  }

  loadBooks(): void {
    this.bookService.getBooks().subscribe({
      next: (data) => {
        this.books = data;
        this.apiError = '';
      },
      error: (e) => {
        this.apiError = e.status === 403 ? 'Librarian only.' : 'Failed to load books.';
      }
    });
  }

  toggleSpeculation(book: Book): void {
    if (!book.id) return;
    const newVal = !book.referenceOnly;
    this.bookService.updateSpeculation(book.id, newVal).subscribe({
      next: (updated) => {
        book.referenceOnly = updated.referenceOnly;
      },
      error: () => {
        alert('Failed to update.');
      }
    });
  }
}
