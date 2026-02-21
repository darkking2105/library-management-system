import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Book } from '../models/book.model';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class BookService {
  private apiUrl = `${environment.apiUrl}/books`;

  constructor(private http: HttpClient) {}

  getBooks(): Observable<Book[]> {
    return this.http.get<Book[]>(this.apiUrl);
  }

  getNewArrivals(): Observable<Book[]> {
    return this.http.get<Book[]>(`${this.apiUrl}/new-arrivals`);
  }

  addBook(book: Book): Observable<Book> {
    return this.http.post<Book>(this.apiUrl, book);
  }

  updateSpeculation(id: number, referenceOnly: boolean): Observable<Book> {
    return this.http.put<Book>(`${environment.apiUrl}/librarian/books/${id}/speculation`, { referenceOnly });
  }
}
