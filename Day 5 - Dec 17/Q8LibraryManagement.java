// Prepared: 17/12/2026
// The static block prints once when Book is first initialized; count is shared by all books.
public class Q8LibraryManagement {
    static class Book {
        private static int totalBooks = 0;
        static { System.out.println("Library book management system is ready."); }
        private final String isbn, title, author;
        Book(String isbn, String title, String author) {
            this.isbn = isbn; this.title = title; this.author = author; totalBooks++;
        }
        void display() { System.out.println("ISBN: " + isbn + ", Title: " + title + ", Author: " + author); }
        static int getTotalBooks() { return totalBooks; }
    }
    public static void main(String[] args) {
        Book[] books = {
            new Book("978-01", "Java Basics", "R. Kumar"),
            new Book("978-02", "Learning OOP", "M. Devi"),
            new Book("978-03", "Data Structures", "A. Raj")
        };
        for (Book book : books) book.display();
        System.out.println("Total books: " + Book.getTotalBooks());
    }
}
