package library;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        // Pre-populate some initial data for testing
        library.addUser(new Student("23188", "kumar (Student)"));
        library.addUser(new Admin("1919", "Dr.k.ram (Admin)"));

        library.addBook(new Book("B1", "Effective Java", "Joshua Bloch"));
        library.addBook(new Book("B2", "Design Patterns", "Gang of Four"));
        library.addBook(new Book("B3", "Clean Code", "Robert C. Martin"));

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. View All Books");
            System.out.println("6. Exit");
            System.out.print("Please enter your choice: ");

            String input = scanner.nextLine();
            int choice = -1;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Book Author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;
                case 2:
                    System.out.print("Enter title or author to search: ");
                    String query = scanner.nextLine();
                    List<Book> searchResults = library.searchBook(query);
                    if (searchResults.isEmpty()) {
                        System.out.println("No books matched the search query.");
                    } else {
                        System.out.println("--- Search Results ---");
                        for (Book b : searchResults) {
                            System.out.println(b.getBookId() + " | " + b.getTitle() + " by " + b.getAuthor());
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter Book ID to issue: ");
                    String issueBookId = scanner.nextLine();
                    System.out.print("Enter User ID: ");
                    String issueUserId = scanner.nextLine();
                    library.issueBook(issueBookId, issueUserId);
                    break;
                case 4:
                    System.out.print("Enter Book ID to return: ");
                    String returnBookId = scanner.nextLine();
                    System.out.print("Enter User ID: ");
                    String returnUserId = scanner.nextLine();
                    library.returnBook(returnBookId, returnUserId);
                    break;
                case 5:
                    library.viewAllBooks();
                    break;
                case 6:
                    isRunning = false;
                    System.out.println("Exiting the Library Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please pick an option between 1 and 6.");
            }
        }
        scanner.close();
    }
}
