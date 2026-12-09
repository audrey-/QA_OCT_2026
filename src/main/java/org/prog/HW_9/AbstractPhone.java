package org.prog.HW_9;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public abstract class AbstractPhone {
    public String color;
    public String model;

    private final Map<Contact, String> contactToNumber = new HashMap<>();
    private final Map<String, Contact> numberToContact = new HashMap<>();

    AbstractPhone(String color, String model) {
        this.color = color;
        this.model = model;
    }

    AbstractPhone() {
    }

    public void addContact(String firstName, String lastName, String number) {
        Contact contact = new Contact(firstName, lastName);
        String cleanNumber = validateNumber(number);

        contactToNumber.put(contact, cleanNumber);
        numberToContact.put(cleanNumber, contact);
    }

    public String findByName(String firstName, String lastName) {
        String number = contactToNumber.get(new Contact(firstName, lastName));
        if (number == null) {
            System.out.println("\nКонтакт " + firstName + " " + lastName + " не найден");
        } else {
            System.out.println("\nНомер контакта " + firstName + " " + lastName + ": " + number);
        }
        return number;
    }

    public Contact findByNumber(String number) {
        Contact contact = numberToContact.get(number);
        if (contact == null) {
            System.out.println("\nКонтакт с номером " + number + " не найден");
        } else {
            System.out.println("\nНайден контакт: " + contact);
        }
        return contact;
    }

    public void printAllContacts() {
        if (contactToNumber.isEmpty()) {
            System.out.println("\nСписок контактов пуст");
            return;
        }
        for (Map.Entry<Contact, String> entry : contactToNumber.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    private String validateNumber(String number) {
        if (number == null || number.isBlank()) {
            throw new IllegalArgumentException("\nНомер телефона не должен быть пустым");
        }
        String trimmed = number.trim();
        if (!trimmed.matches("\\d{5,15}")) {
            throw new IllegalArgumentException(
                    "\nНомер должен содержать только цифры (от 5 до 15 символов): " + trimmed
            );
        }
        return trimmed;
    }

    public void equalsColor(Object obj) {
        if (obj instanceof AbstractPhone phone) {
            if (Objects.equals(phone.color, this.color)) {
                System.out.println("\nЦвет телефонов совпадает - " + this.color);
            } else {
                System.out.println("\nЦвет телефонов не совпадает");
            }
        } else {
            System.out.println("\nЦвет телефонов не совпадает");
        }
    }

    public void equalsModel(Object obj) {
        if (obj instanceof AbstractPhone phone) {
            if (Objects.equals(phone.model, this.model)) {
                System.out.println("\nМодель телефонов совпадает - " + this.model);
            } else {
                System.out.println("\nМодель телефонов не совпадает");
            }
        } else {
            System.out.println("\nМодель телефонов не совпадает");
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.color, this.model);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractPhone phone)) {
            return false;
        }
        return Objects.equals(phone.color, this.color) && Objects.equals(phone.model, this.model);
    }

    public void equalsHashCode(Object obj) {
        if (obj instanceof AbstractPhone phone) {
            if (phone.hashCode() == this.hashCode()) {
                System.out.println("\nХеш код телефонов совпадает");
            } else {
                System.out.println("\nХеш код телефонов не совпадает");
            }
        } else {
            System.out.println("\nХеш код телефонов не совпадает");
        }
    }
}