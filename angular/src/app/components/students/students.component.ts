import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { StudentService } from '../../services/student.service';
import { AuthService } from '../../services/auth.service';
import { Student } from '../../models/student.model';

@Component({
  selector: 'app-students',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './students.component.html',
  styleUrls: ['./students.component.css']
})
export class StudentsComponent implements OnInit {
  students: Student[] = [];
  newStudent: Student = { name: '', email: '', studentId: '', department: '' };
  editingStudent: Student | null = null;
  apiError = '';

  constructor(
    private studentService: StudentService,
    public authService: AuthService
  ) {}

  ngOnInit(): void {
    this.loadStudents();
  }

  loadStudents(): void {
    this.studentService.getStudents().subscribe({
      next: (data) => {
        this.students = data;
        this.apiError = '';
      },
      error: () => {
        this.apiError = 'Backend not reachable. Start Spring Boot.';
      }
    });
  }

  canManageStudents(): boolean {
    return this.authService.isAdmin() || this.authService.isLibrarian();
  }

  addStudent(): void {
    if (!this.canManageStudents()) {
      alert('Only Librarians and Admins can add students.');
      return;
    }

    this.studentService.addStudent(this.newStudent).subscribe({
      next: () => {
        this.loadStudents();
        this.newStudent = { name: '', email: '', studentId: '', department: '' };
      },
      error: () => {
        alert('Could not add student. Is the backend running?');
      }
    });
  }

  editStudent(student: Student): void {
    if (!this.canManageStudents()) {
      alert('Only Librarians and Admins can edit students.');
      return;
    }
    this.editingStudent = { ...student };
  }

  updateStudent(): void {
    if (!this.canManageStudents()) {
      alert('Only Librarians and Admins can update students.');
      return;
    }

    if (!this.editingStudent || !this.editingStudent.id) return;
    this.studentService.updateStudent(this.editingStudent.id, this.editingStudent).subscribe({
      next: () => {
        this.loadStudents();
        this.editingStudent = null;
      },
      error: () => {
        alert('Could not update student. Check backend.');
      }
    });
  }

  cancelEdit(): void {
    this.editingStudent = null;
  }

  deleteStudent(id: number | undefined): void {
    if (!this.canManageStudents()) {
      alert('Only Librarians and Admins can delete students.');
      return;
    }

    if (!id) return;
    if (confirm('Delete this student? This will remove their login access.')) {
      this.studentService.deleteStudent(id).subscribe({
        next: () => {
          this.loadStudents();
        },
        error: () => {
          alert('Could not delete. Check backend.');
        }
      });
    }
  }
}
