package util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import model.Book;

public class FileManager {

    public static void saveBooks(List<Book> books, String fileName)
            throws IOException {

        Path path = Paths.get(fileName);

        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                path, StandardCharsets.UTF_8)) {

            for (Book book : books) {

                String title = encode(book.getTitle());
                String author = encode(book.getAuthor());
                String category = encode(book.getCategory());

                String record = book.getBookId() + "|"
                        + title + "|"
                        + author + "|"
                        + category + "|"
                        + book.isAvailable();

                writer.write(record);
                writer.newLine();
            }
        }
    }

    public static List<Book> loadBooks(String fileName)
            throws IOException {

        List<Book> books = new ArrayList<>();
        Path path = Paths.get(fileName);

        if (!Files.exists(path)) {
            return books;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 5) {
                        throw new IllegalArgumentException(
                                "Invalid record format");
                    }

                    int id = Integer.parseInt(data[0]);
                    String title = decode(data[1]);
                    String author = decode(data[2]);
                    String category = decode(data[3]);

                    if (!data[4].equals("true")
                            && !data[4].equals("false")) {
                        throw new IllegalArgumentException(
                                "Invalid availability value");
                    }

                    boolean available = Boolean.parseBoolean(data[4]);

                    books.add(new Book(
                            id, title, author, category, available));

                } catch (IllegalArgumentException e) {
                    throw new IOException(
                            "Invalid data at line " + lineNumber, e);
                }
            }
        }

        return books;
    }

    private static String encode(String value) {
        return Base64.getEncoder().encodeToString(
                value.getBytes(StandardCharsets.UTF_8));
    }

    private static String decode(String value) {
        return new String(
                Base64.getDecoder().decode(value),
                StandardCharsets.UTF_8);
    }
}