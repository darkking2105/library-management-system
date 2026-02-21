import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../services/auth.service';
import { AuthRequest } from '../../models/auth.model';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  credentials: AuthRequest = { email: '', password: '' };
  loginError = '';
  loginLoading = false;

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  login(): void {
    this.loginError = '';
    this.loginLoading = true;

    this.authService.login(this.credentials).subscribe({
      next: (response) => {
        this.loginLoading = false;
        if (response.role === 'ADMIN') {
          this.router.navigate(['/admin/dashboard']);
        } else if (response.role === 'LIBRARIAN') {
          this.router.navigate(['/librarian/speculation']);
        } else if (response.role === 'STUDENT') {
          this.router.navigate(['/student/dashboard']);
        } else {
          this.router.navigate(['/']);
        }
      },
      error: (err) => {
        this.loginLoading = false;
        if (!err.status || err.status === 0) {
          this.loginError = 'Cannot reach server. Is the backend running?';
        } else if (err.status === 401) {
          this.loginError = 'Invalid email or password.';
        } else {
          this.loginError = `Login failed (status ${err.status}).`;
        }
      }
    });
  }

  seedUsers(): void {
    this.authService.seedUsers().subscribe({
      next: () => {
        this.loginError = '';
        alert('Default users created. Try logging in with admin@library.com / admin123');
      },
      error: () => {
        alert('Seed failed. Is the backend running?');
      }
    });
  }
}
