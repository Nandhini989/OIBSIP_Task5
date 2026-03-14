import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean issued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    void display() {
        System.out.println(id + " | " + title + " | " + author + " | " + (issued ? "Issued" : "Available"));
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(int id, String title, String author) {
        books.add(new Book(id, title, author));
        System.out.println("Book added successfully.");
    }

    void viewBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    void searchBook(String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                b.display();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    void issueBook(int id) {
        for (Book b : books) {
            if (b.id == id && !b.issued) {
                b.issued = true;
                System.out.println("Book issued successfully.");
                return;
            }
        }
        System.out.println("Book unavailable.");
    }

    void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id && b.issued) {
                b.issued = false;
                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("Invalid return request.");
    }

    void deleteBook(int id) {
        books.removeIf(b -> b.id == id);
        System.out.println("Book deleted.");
    }
}

public class LibraryManagmentSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Admin Login");
            System.out.println("2. User Menu");
            System.out.println("3. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    adminMenu(sc, library);
                    break;

                case 2:
                    userMenu(sc, library);
                    break;

                case 3:
                    System.out.println("Thank you.");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 3);

        sc.close();
    }

    static void adminMenu(Scanner sc, Library library) {

        int choice;

        do {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. View Books");
            System.out.println("4. Back");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    library.addBook(id, title, author);
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    library.deleteBook(sc.nextInt());
                    break;

                case 3:
                    library.viewBooks();
                    break;
            }

        } while (choice != 4);
    }

    static void userMenu(Scanner sc, Library library) {

        int choice;

        do {
            System.out.println("\n--- USER MENU ---");
            System.out.println("1. View Books");
            System.out.println("2. Search Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Back");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.viewBooks();
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    library.searchBook(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    library.issueBook(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    library.returnBook(sc.nextInt());
                    break;
            }

        } while (choice != 5);
    }
}