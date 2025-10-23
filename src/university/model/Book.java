package university.model;

import university.util.Utils;
import java.util.List;
import java.util.Objects;

public class Book {
    private String title;
    private List<Author> authors;
    private String isbn;

    protected String category = "General"; // protected поле для демонстрації доступу

    public Book(String title, List<Author> authors, String isbn) {
        if (!Utils.validateString(title) || !Utils.validateString(isbn)) {
            throw new IllegalArgumentException("Invalid book data");
        }
        if (authors == null || authors.isEmpty()) {
            throw new IllegalArgumentException("Book must have at least one author");
        }

        this.title = title;
        this.authors = authors;
        this.isbn = isbn;
    }

    // Factory Method
    public static Book of(String title, List<Author> authors, String isbn) {
        return new Book(title, authors, isbn);
    }

    public String getTitle() { return title; }
    public List<Author> getAuthors() { return authors; }
    public String getIsbn() { return isbn; }
    public String getCategory() { return category; } // Додано геттер для category

    @Override
    public String toString() {
        return "Book: " + title + " | Authors: " + authors + " | ISBN: " + isbn;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return Objects.equals(title, book.title) &&
                Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, isbn);
    }
}