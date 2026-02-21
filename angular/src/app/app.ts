import { Component, OnInit } from '@angular/core';
import { Router, RouterOutlet, RouterLink, NavigationEnd } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AuthService } from './services/auth.service';
import { filter } from 'rxjs';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterOutlet, RouterLink],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App implements OnInit {
  currentPath = '/';
  currentRole: string | null = null;
  userEmail: string | null = null;
  isLoggedIn = false;

  constructor(
    public authService: AuthService,
    private router: Router
  ) {
    // Listen to route changes
    this.router.events.pipe(
      filter(event => event instanceof NavigationEnd)
    ).subscribe((event: any) => {
      this.currentPath = event.url;
    });
  }

  ngOnInit(): void {
    // Subscribe to role changes
    this.authService.role$.subscribe(role => {
      this.currentRole = role;
      this.isLoggedIn = !!role;
      this.userEmail = this.authService.getEmail();
    });
  }

  isActive(path: string): boolean {
    return this.currentPath === path || (this.currentPath === '/' && path === '/');
  }

  // Role checking methods
  isAdmin(): boolean {
    return this.currentRole === 'ADMIN';
  }

  isLibrarian(): boolean {
    return this.currentRole === 'LIBRARIAN';
  }

  isStudent(): boolean {
    return this.currentRole === 'STUDENT';
  }

  canAccessSpeculation(): boolean {
    return this.isAdmin() || this.isLibrarian();
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/']);
  }
}
