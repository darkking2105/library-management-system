export interface BorrowRecord {
  id?: number;
  studentId: number;
  isbn: string;
  borrowDate?: string;
  dueDate?: string;
  returned?: boolean;
  studentName?: string;
  bookTitle?: string;
}

export interface BorrowRequest {
  studentId: number;
  isbn: string;
}
