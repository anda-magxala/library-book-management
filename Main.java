import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    String author;
    boolean isBorrowed;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(String title, String author) {
        books.add(new Book(title, author));
    }

    void showBooks() {
        System.out.println("\n--- All Books ---");
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            String status = b.isBorrowed ? "BORROWED" : "AVAILABLE";
            System.out.println((i + 1) + ". " + b.title + " by " + b.author + " [" + status + "]");
        }
    }

    void borrowBook(int index) {
        if (index < 0 || index >= books.size()) {
            System.out.println("Invalid book number.");
            return;
        }

        Book b = books.get(index);

        if (b.isBorrowed) {
            System.out.println("Sorry, '" + b.title + "' has already been borrowed.");
        } else {
            b.isBorrowed = true;
            System.out.println("You have borrowed: " + b.title);
        }
    }

    void returnBook(int index) {
        if (index < 0 || index >= books.size()) {
            System.out.println("Invalid book number.");
            return;
        }

        Book b = books.get(index);

        if (!b.isBorrowed) {
            System.out.println("'" + b.title + "' was not borrowed.");
        } else {
            b.isBorrowed = false;
            System.out.println("You have returned: " + b.title);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        library.addBook("Atomic Habits", "James Clear");
        library.addBook("The Alchemist", "Paulo Coelho");
        library.addBook("Rich Dad Poor Dad", "Robert Kiyosaki");
        library.addBook("Think and Grow Rich", "Napoleon Hill");

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Show books");
            System.out.println("2. Borrow a book");
            System.out.println("3. Return a book");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();

            if (choice == 1) {
                library.showBooks();
            } else if (choice == 2) {
                library.showBooks();
                System.out.print("Enter book number to borrow: ");
                int num = scanner.nextInt();
                library.borrowBook(num - 1);
            } else if (choice == 3) {
                library.showBooks();
                System.out.print("Enter book number to return: ");
                int num = scanner.nextInt();
                library.returnBook(num - 1);
            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}