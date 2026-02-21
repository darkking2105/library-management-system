import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { AuthRequest, AuthResponse } from '../models/auth.model';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = environment.apiUrl;
  private tokenSubject = new BehaviorSubject<string | null>(this.getToken());
  private roleSubject = new BehaviorSubject<string | null>(this.getRole());
  
  // Observable streams for components to subscribe to
  public token$ = this.tokenSubject.asObservable();
  public role$ = this.roleSubject.asObservable();

  constructor(private http: HttpClient) {}

  login(credentials: AuthRequest): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(`${this.apiUrl}/auth/login`, credentials).pipe(
      tap(response => {
        localStorage.setItem('token', response.token);
        localStorage.setItem('role', response.role);
        localStorage.setItem('email', response.email);
        if (response.referenceId) {
          localStorage.setItem('refId', response.referenceId.toString());
        }
        this.tokenSubject.next(response.token);
        this.roleSubject.next(response.role);
      })
    );
  }

  logout(): void {
    localStorage.removeItem('token');
    localStorage.removeItem('role');
    localStorage.removeItem('email');
    localStorage.removeItem('refId');
    this.tokenSubject.next(null);
    this.roleSubject.next(null);
  }

  getToken(): string | null {
    return localStorage.getItem('token');
  }

  getRole(): string | null {
    return localStorage.getItem('role');
  }

  getEmail(): string | null {
    return localStorage.getItem('email');
  }

  isLoggedIn(): boolean {
    return !!this.getToken();
  }

  isAdmin(): boolean {
    return this.getRole() === 'ADMIN';
  }

  isLibrarian(): boolean {
    return this.getRole() === 'LIBRARIAN';
  }

  isStudent(): boolean {
    return this.getRole() === 'STUDENT';
  }

  seedUsers(): Observable<any> {
    return this.http.post(`${this.apiUrl}/auth/seed`, {});
  }

  checkBackend(): Observable<any> {
    return this.http.get(`${this.apiUrl}/auth/check`);
  }
}
