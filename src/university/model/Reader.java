package university.model;

import university.util.Utils;
import java.util.Objects;

public class Reader {
    private String firstName;
    private String lastName;
    private int readerId;

    public Reader(String firstName, String lastName, int readerId) {
        if (!Utils.validateString(firstName) || !Utils.validateString(lastName)) {
            throw new IllegalArgumentException("Invalid reader name");
        }
        if (!Utils.validateYear(1900 + readerId)) { // просто для демонстрації валідації
            throw new IllegalArgumentException("Invalid reader ID (example check)");
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.readerId = readerId;
    }

    // Factory Method
    public static Reader of(String firstName, String lastName, int readerId) {
        return new Reader(firstName, lastName, readerId);
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getReaderId() { return readerId; }

    @Override
    public String toString() {
        return "Reader: " + firstName + " " + lastName + " [ID=" + readerId + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reader)) return false;
        Reader reader = (Reader) o;
        return readerId == reader.readerId &&
                Objects.equals(firstName, reader.firstName) &&
                Objects.equals(lastName, reader.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, readerId);
    }
}
