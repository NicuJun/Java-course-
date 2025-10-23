
package university.model;

import university.util.Utils;
import java.util.Objects;

public class Author {
    private String firstName;
    private String lastName;
    private int birthYear;

    // Конструктор
    public Author(String firstName, String lastName, int birthYear) {
        if (!Utils.validateString(firstName) || !Utils.validateString(lastName)) {
            throw new IllegalArgumentException("Invalid name data");
        }
        if (!Utils.validateYear(birthYear)) {
            throw new IllegalArgumentException("Invalid birth year");
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.birthYear = birthYear;
    }

    // Factory Method
    public static Author of(String firstName, String lastName, int birthYear) {
        return new Author(firstName, lastName, birthYear);
    }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getBirthYear() { return birthYear; }

    // toString, equals, hashCode
    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + birthYear + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Author)) return false;
        Author author = (Author) o;
        return birthYear == author.birthYear &&
                Objects.equals(firstName, author.firstName) &&
                Objects.equals(lastName, author.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, birthYear);
    }
}
