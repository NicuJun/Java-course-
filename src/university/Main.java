package university;

import university.model.*;
import university.util.Utils;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Utils.printSeparator();
        System.out.println("=== VALID OBJECTS ===");

        Author orwell = Author.of("George", "Orwell", 1903);
        Author huxley = Author.of("Aldous", "Huxley", 1894);
        Book book1 = Book.of("1984", List.of(orwell), "ISBN12345");
        Reader reader1 = Reader.of("Ivan", "Petrenko", 25);

        System.out.println(orwell);
        System.out.println(book1);
        System.out.println(reader1);

        Utils.printSeparator();
        System.out.println("=== ACCESSING PROTECTED FIELD ===");
        System.out.println("Book category: " + book1.getCategory()); // Оновлено

        Utils.printSeparator();
        System.out.println("=== INVALID OBJECTS (VALIDATION) ===");
        try {
            Author bad = Author.of("", "Smith", 2026);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }

        try {
            Reader badReader = Reader.of(null, "Ivanov", -10);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }

        Utils.printSeparator();
        System.out.println("=== EQUALITY CHECK ===");
        Book another1984 = Book.of("1984", List.of(orwell), "ISBN12345");
        System.out.println("book1 equals another1984? " + book1.equals(another1984));
    }
}