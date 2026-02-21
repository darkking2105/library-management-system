export interface Book {
  id?: number;
  title: string;
  author: string;
  isbn: string;
  category?: string;
  price?: number;
  available?: boolean;
  referenceOnly?: boolean;
}
