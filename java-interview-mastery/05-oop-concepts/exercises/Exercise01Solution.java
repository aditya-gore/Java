/**
 * Exercise 01 Solution: Library Management System
 * Demonstrates abstract class, inheritance, and polymorphism.
 */
public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== Library Management System ===\n");

        Book book = new Book("B001", "Effective Java", "Joshua Bloch", "978-0134685991", 416);
        Magazine magazine = new Magazine("M001", "Java Magazine", 42, "Oracle");
        DVD dvd = new DVD("D001", "Java Tutorial Series", "Tech Edu", 120);

        LibraryItem[] items = { book, magazine, dvd };

        System.out.println("--- Processing items polymorphically ---");
        for (LibraryItem item : items) {
            System.out.println(item.getItemType() + ": " + item.getTitle() + " (Available: " + item.isAvailable() + ")");
            item.checkout();
            System.out.println("  After checkout: Available = " + item.isAvailable());
            item.returnItem();
            System.out.println("  After return: Available = " + item.isAvailable());
            System.out.println();
        }
    }
}

abstract class LibraryItem {
    private final String id;
    private final String title;
    private boolean isAvailable;

    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
        this.isAvailable = true;
    }

    public abstract String getItemType();

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void checkout() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("  Checked out: " + title);
        } else {
            System.out.println("  Already checked out: " + title);
        }
    }

    public void returnItem() {
        isAvailable = true;
        System.out.println("  Returned: " + title);
    }
}

class Book extends LibraryItem {
    private final String author;
    private final String isbn;
    private final int pages;

    public Book(String id, String title, String author, String isbn, int pages) {
        super(id, title);
        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPages() {
        return pages;
    }
}

class Magazine extends LibraryItem {
    private final int issueNumber;
    private final String publisher;

    public Magazine(String id, String title, int issueNumber, String publisher) {
        super(id, title);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    @Override
    public String getItemType() {
        return "Magazine";
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }
}

class DVD extends LibraryItem {
    private final String director;
    private final int durationMinutes;

    public DVD(String id, String title, String director, int durationMinutes) {
        super(id, title);
        this.director = director;
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getItemType() {
        return "DVD";
    }

    public String getDirector() {
        return director;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
}
