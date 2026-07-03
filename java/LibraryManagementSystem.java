import java.util.*;

class Book {
    int bookId;
    String title;
    String author;
    boolean issued;

    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    void display() {
        System.out.printf("%-6d %-20s %-15s %-8s%n", bookId, title, author, issued ? "Issued" : "Available");
    }
}

public class LibraryManagementSystem {
    private static List<Book> books = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> issueBook();
                case 4 -> returnBook();
                case 5 -> searchByTitle();
                case 6 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (choice != 6);
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Library Management System =====");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Issue Book");
        System.out.println("4. Return Book");
        System.out.println("5. Search Book by Title");
        System.out.println("6. Exit");
    }

    private static void addBook() {
        int id = readInt("Enter Book ID: ");
        sc.nextLine();
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Author: ");
        String author = sc.nextLine();
        books.add(new Book(id, title, author));
        System.out.println("Book added successfully.");
    }

    private static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        System.out.printf("%-6s %-20s %-15s %-8s%n", "ID", "Title", "Author", "Status");
        for (Book b : books) b.display();
    }

    private static void issueBook() {
        int id = readInt("Enter Book ID to issue: ");
        for (Book b : books) {
            if (b.bookId == id) {
                if (b.issued) {
                    System.out.println("Book already issued.");
                } else {
                    b.issued = true;
                    System.out.println("Book issued successfully.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    private static void returnBook() {
        int id = readInt("Enter Book ID to return: ");
        for (Book b : books) {
            if (b.bookId == id) {
                if (!b.issued) {
                    System.out.println("Book was not issued.");
                } else {
                    b.issued = false;
                    System.out.println("Book returned successfully.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    private static void searchByTitle() {
        sc.nextLine();
        System.out.print("Enter title to search: ");
        String title = sc.nextLine();
        boolean found = false;
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                b.display();
                found = true;
            }
        }
        if (!found) System.out.println("No matching book found.");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. " + prompt);
            sc.next();
        }
        return sc.nextInt();
    }
}
