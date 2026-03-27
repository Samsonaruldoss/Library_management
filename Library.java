package library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Library implements LibraryService {
    private List<Book> books;
    private List<User> users;

    private static final long ALLOWED_DAYS = 14;

    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public void addUser(User user) {
        users.add(user);
    }

    @Override
    public void addBook(Book book) {
        if (book != null) {
            books.add(book);
            System.out.println("Book added successfully: " + book.getTitle());
        }
    }

    @Override
    public void issueBook(String bookId, String userId) {
        try {
            Book book = findBookById(bookId);
            User user = findUserById(userId);

            if (book == null) {
                System.out.println("Failed to issue: Book not found with ID " + bookId);
                return;
            }

            if (user == null) {
                System.out.println("Failed to issue: User not found with ID " + userId);
                return;
            }

            if (!book.isAvailable()) {
                System.out.println("Failed to issue: Book is already issued.");
                return;
            }

            if (user.getIssuedBooks().size() >= user.getMaxBooksAllowed()) {
                System.out.println("Failed to issue: User has reached the maximum borrowing limit (" + user.getMaxBooksAllowed() + " books).");
                return;
            }

            // Perform issuing
            book.setAvailable(false);
            book.setIssuedDate(LocalDate.now());
            user.issueBook(book);

            System.out.println("Success! Book '" + book.getTitle() + "' issued to " + user.getName() + ".");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred while issuing: " + e.getMessage());
        }
    }

    @Override
    public void returnBook(String bookId, String userId) {
        try {
            Book book = findBookById(bookId);
            User user = findUserById(userId);

            if (book == null || user == null) {
                System.out.println("Invalid Book ID or User ID for return.");
                return;
            }

            if (!user.getIssuedBooks().contains(book)) {
                System.out.println("Return failed: This book was not issued to this user.");
                return;
            }

            // Calculate Fine
            LocalDate issueDate = book.getIssuedDate();
            if (issueDate != null) {
                LocalDate today = LocalDate.now();
                long daysIssued = ChronoUnit.DAYS.between(issueDate, today);

                if (daysIssued > ALLOWED_DAYS) {
                    long delayDays = daysIssued - ALLOWED_DAYS;
                    double fine = delayDays * user.getDailyFineRate();
                    System.out.println("Book is returned " + delayDays + " days late.");
                    if (fine > 0) {
                        System.out.println("Fine amount to be paid: $" + fine);
                    }
                } else {
                    System.out.println("Book returned on time. No fine.");
                }
            }

            // Perform return
            book.setAvailable(true);
            book.setIssuedDate(null);
            user.returnBook(book);

            System.out.println("Success! Book returned to library.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred while returning: " + e.getMessage());
        }
    }

    @Override
    public List<Book> searchBook(String query) {
        List<Book> result = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            return result;
        }

        String lowerQuery = query.toLowerCase();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(lowerQuery) || 
                book.getAuthor().toLowerCase().contains(lowerQuery)) {
                result.add(book);
            }
        }
        return result;
    }

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The library is currently empty.");
            return;
        }
        System.out.println("--- All Books in Library ---");
        for (Book book : books) {
            String status = book.isAvailable() ? "Available" : "Issued";
            System.out.println("ID: " + book.getBookId() + " | Title: " + book.getTitle() + 
                               " | Author: " + book.getAuthor() + " | Status: " + status);
        }
    }

    private Book findBookById(String bookId) {
        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(bookId)) {
                return b;
            }
        }
        return null;
    }

    private User findUserById(String userId) {
        for (User u : users) {
            if (u.getUserId().equalsIgnoreCase(userId)) {
                return u;
            }
        }
        return null;
    }
}
