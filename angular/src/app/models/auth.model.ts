export interface AuthRequest {
  email: string;
  password: string;
}

export interface AuthResponse {
  token: string;
  email: string;
  role: string;
  referenceId?: number;
}

export interface AdminDashboard {
  totalBooks: number;
  totalBorrowed: number;
  borrowerDetails: BorrowerDetail[];
}

export interface BorrowerDetail {
  borrowId: number;
  borrowerName: string;
  borrowerEmail: string;
  studentId: string;
  bookTitle: string;
  bookIsbn: string;
  borrowDate: string;
  dueDate: string;
  returned: boolean;
}
