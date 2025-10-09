package main;
import book.Book;

public class Main {
    public static void main(String[] args) {
        Book[] books = createBooks();

        System.out.println("---- Всі книги ----");
        printBooks(books);

        System.out.println("\n---- Книги автора 'George Orwell' ----");
        printByAuthor(books, "George Orwell");

        System.out.println("\n---- Книги видавництва 'Penguin' ----");
        printByPublisher(books, "Penguin");

        System.out.println("\n---- Книги, видані після 2000 року ----");
        printAfterYear(books, 2000);
    }

    private static Book[] createBooks() {
        return new Book[] {
                new Book(1, "1984", "George Orwell", "Penguin", 1949, 328, 12.99),
                new Book(2, "Animal Farm", "George Orwell", "Penguin", 1945, 112, 6.99),
                new Book(3, "Clean Code", "Robert C. Martin", "Prentice Hall", 2008, 464, 34.95),
                new Book(4, "The Pragmatic Programmer", "Andrew Hunt", "Addison-Wesley", 1999, 352, 39.99),

        };
    }

    private static void printBooks(Book[] books) {
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public static void printByAuthor(Book[] books, String author) {
        boolean found = false;
        for (Book b : books) {
            if (b.getAuthor() != null && b.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("Книг цього автора не знайдено.");
    }

    public static void printByPublisher(Book[] books, String publisher) {
        boolean found = false;
        for (Book b : books) {
            if (b.getPublisher() != null && b.getPublisher().equalsIgnoreCase(publisher)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("Книг цього видавництва не знайдено.");
    }

    public static void printAfterYear(Book[] books, int year) {
        boolean found = false;
        for (Book b : books) {
            if (b.getYear() > year) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("Книг після " + year + " не знайдено.");
    }
}
