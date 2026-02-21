import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { BorrowRecord, BorrowRequest } from '../models/borrow.model';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class BorrowService {
  private apiUrl = `${environment.apiUrl}/borrows`;

  constructor(private http: HttpClient) {}

  getBorrows(): Observable<BorrowRecord[]> {
    return this.http.get<BorrowRecord[]>(this.apiUrl);
  }

  borrowBook(request: BorrowRequest): Observable<BorrowRecord> {
    return this.http.post<BorrowRecord>(this.apiUrl, request);
  }

  returnBook(id: number): Observable<string> {
    return this.http.put(`${this.apiUrl}/${id}/return`, {}, { responseType: 'text' });
  }
}
