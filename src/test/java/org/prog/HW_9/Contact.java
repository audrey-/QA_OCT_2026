package org.prog.HW_9;

import java.util.Objects;

public class Contact {
    private final String firstName;
    private final String lastName;

    public Contact(String firstName, String lastName) {
        this.firstName = requireNonBlank(firstName, "Имя");
        this.lastName = requireNonBlank(lastName, "Фамилия");
    }

    private String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " не должно быть пустым");
        }
        return value.trim();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contact contact)) return false;
        return Objects.equals(firstName, contact.firstName)
                && Objects.equals(lastName, contact.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName);
    }

   @Override
   public String toString() {
        return firstName + " " + lastName;
    }
}