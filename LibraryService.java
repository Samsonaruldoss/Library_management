package library;

import java.util.List;

public interface LibraryService {
    void addBook(Book book);
    void issueBook(String bookId, String userId);
    void returnBook(String bookId, String userId);
    List<Book> searchBook(String query);
}
