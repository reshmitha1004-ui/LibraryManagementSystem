package service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import model.Book;
import util.GenericRepository;
import util.FileManager;
import exception.BookNotFoundException;

public class LibraryService {

    private GenericRepository<Book> repository =
            new GenericRepository<>();

    // Add a new book
    public void addBook(Book book) {

        validateBook(book);

        boolean added = repository.add(book.getBookId(), book);

        if (!added) {
            throw new IllegalArgumentException(
                    "Book ID already exists!");
        }

        System.out.println("Book added successfully!");
    }

    // View all books
    public List<Book> getAllBooks() {
        return repository.getAll();
    }

    // Search book by ID
    public Book searchBook(int id) throws BookNotFoundException {

        return repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(
                        "Book with ID " + id + " not found."));
    }

    // Sort books by title using Comparator and lambda
    public List<Book> sortBooksByTitle() {

        List<Book> books = repository.getAll();

        books.sort((b1, b2) ->
                b1.getTitle().compareToIgnoreCase(b2.getTitle()));

        return books;
    }

    // Sort books by author
    public List<Book> sortBooksByAuthor() {

        List<Book> books = repository.getAll();

        books.sort(Comparator.comparing(
                Book::getAuthor,
                String.CASE_INSENSITIVE_ORDER));

        return books;
    }

    // Filter available books using Stream API
    public List<Book> getAvailableBooks() {

        return repository.getAll()
                .stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    // Update book details
    public void updateBook(int id, String title,
                           String author, String category)
            throws BookNotFoundException {

        validateText(title, author, category);

        Book book = searchBook(id);

        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);

        System.out.println("Book updated successfully!");
    }

    // Delete a book
    public void deleteBook(int id) throws BookNotFoundException {

        if (!repository.remove(id)) {
            throw new BookNotFoundException(
                    "Book with ID " + id + " not found.");
        }

        System.out.println("Book deleted successfully!");
    }

    // Save books to file
    public void saveBooks(String fileName) throws IOException {

        FileManager.saveBooks(repository.getAll(), fileName);

        System.out.println("Book records saved successfully!");
    }

    // Load books from file
    public void loadBooks(String fileName) throws IOException {

        List<Book> loadedBooks = FileManager.loadBooks(fileName);
        Set<Integer> seenIds = new HashSet<>();

        for (Book book : loadedBooks) {

            try {
                validateBook(book);
            } catch (IllegalArgumentException e) {
                throw new IOException("Invalid book data in file.", e);
            }

            if (!seenIds.add(book.getBookId())) {
                throw new IOException(
                        "Duplicate book ID in saved file: "
                                + book.getBookId());
            }
        }

        repository.clear();

        for (Book book : loadedBooks) {
            repository.add(book.getBookId(), book);
        }

        System.out.println("Book records loaded successfully!");
    }

    // Validate book information
    private void validateBook(Book book) {

        if (book == null || book.getBookId() <= 0) {
            throw new IllegalArgumentException("Invalid book ID!");
        }

        validateText(
                book.getTitle(),
                book.getAuthor(),
                book.getCategory());
    }

    private void validateText(String title, String author,
                              String category) {

        if (title == null || title.trim().isEmpty()
                || author == null || author.trim().isEmpty()
                || category == null || category.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Book details cannot be empty!");
        }
    }
}