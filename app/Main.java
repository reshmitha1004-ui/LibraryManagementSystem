package app;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

import model.Book;
import service.LibraryService;
import exception.BookNotFoundException;

public class Main {

    private static final String FILE_PATH = "data/books.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryService();

        // Load previously saved books
        if (Files.exists(Paths.get(FILE_PATH))) {
            try {
                service.loadBooks(FILE_PATH);
            } catch (IOException e) {
                System.out.println("Unable to load records: "
                        + e.getMessage());
            }
        }

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Sort Books");
            System.out.println("5. View Available Books");
            System.out.println("6. Update Book Details");
            System.out.println("7. Save Records");
            System.out.println("8. Exit");

            choice = readInt(sc, "Enter your choice: ");

            try {
                switch (choice) {

                    case 1:
                        System.out.println("\n--- Add New Book ---");

                        int id = readInt(sc, "Enter Book ID: ");

                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author Name: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        boolean available =
                                readBoolean(sc, "Is the book available? (yes/no): ");

                        Book book = new Book(
                                id, title, author, category, available);

                        service.addBook(book);
                        break;

                    case 2:
                        System.out.println("\n--- All Books ---");
                        displayBooks(service.getAllBooks());
                        break;

                    case 3:
                        System.out.println("\n--- Search Book ---");

                        int searchId =
                                readInt(sc, "Enter Book ID to search: ");

                        Book found = service.searchBook(searchId);
                        found.displayDetails();
                        break;

                    case 4:
                        System.out.println("\n1. Sort by Title");
                        System.out.println("2. Sort by Author");

                        int sortChoice =
                                readInt(sc, "Enter sorting choice: ");

                        if (sortChoice == 1) {
                            displayBooks(service.sortBooksByTitle());
                        } else if (sortChoice == 2) {
                            displayBooks(service.sortBooksByAuthor());
                        } else {
                            System.out.println("Invalid sorting choice!");
                        }
                        break;

                    case 5:
                        System.out.println("\n--- Available Books ---");
                        displayBooks(service.getAvailableBooks());
                        break;

                    case 6:
                        System.out.println("\n--- Update Book Details ---");

                        int updateId =
                                readInt(sc, "Enter Book ID to update: ");

                        System.out.print("Enter New Title: ");
                        String newTitle = sc.nextLine();

                        System.out.print("Enter New Author: ");
                        String newAuthor = sc.nextLine();

                        System.out.print("Enter New Category: ");
                        String newCategory = sc.nextLine();

                        service.updateBook(
                                updateId, newTitle, newAuthor, newCategory);
                        break;

                    case 7:
                        service.saveBooks(FILE_PATH);
                        break;

                    case 8:
                        service.saveBooks(FILE_PATH);
                        System.out.println("Thank you for using "
                                + "Library Management System!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (BookNotFoundException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }

        } while (choice != 8);

        sc.close();
    }

    // Read integer input with validation
    private static int readInt(Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    // Read yes/no input
    private static boolean readBoolean(Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("yes")
                    || input.equalsIgnoreCase("y")) {
                return true;
            }

            if (input.equalsIgnoreCase("no")
                    || input.equalsIgnoreCase("n")) {
                return false;
            }

            System.out.println("Please enter yes or no.");
        }
    }

    // Display book records
    private static void displayBooks(List<Book> books) {

        if (books.isEmpty()) {
            System.out.println("No book records found.");
            return;
        }

        for (Book book : books) {
            book.displayDetails();
        }
    }
}