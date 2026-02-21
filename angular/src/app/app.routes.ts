import { Routes } from '@angular/router';
import { HomeComponent } from './components/home/home.component';
import { LoginComponent } from './components/login/login.component';
import { BooksComponent } from './components/books/books.component';
import { StudentsComponent } from './components/students/students.component';
import { BorrowsComponent } from './components/borrows/borrows.component';
import { AdminDashboardComponent } from './components/admin-dashboard/admin-dashboard.component';
import { LibrarianSpeculationComponent } from './components/librarian-speculation/librarian-speculation.component';
import { StudentDashboardComponent } from './components/student-dashboard/student-dashboard.component';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'login', component: LoginComponent },
  { path: 'books', component: BooksComponent },
  { path: 'students', component: StudentsComponent },
  { path: 'borrows', component: BorrowsComponent },
  { path: 'admin/dashboard', component: AdminDashboardComponent },
  { path: 'librarian/speculation', component: LibrarianSpeculationComponent },
  { path: 'student/dashboard', component: StudentDashboardComponent },
  { path: '**', redirectTo: '' }
];
