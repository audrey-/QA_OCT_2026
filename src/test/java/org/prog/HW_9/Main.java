package org.prog.HW_9;

//       TODO: Make a data structure that will:
//      - Attach unique contacts to individual phones (create contact object OR make it Map)
//      - Add method that will return phone number of a contact by its name
//      - Add method that will return contact name by its number
//      example: Contact "Bob" has phone "123456789"
//      method 1: accepts "Bob" returns "123456789"
//      method 2: accepts "123456789" returns "Bob"



import org.junit.jupiter.api.Test;

public class Main {
@Test
public void testPhoneBook() {
        Android a = new Android("black", "Samsung");
        Apple iphone = new Apple("blue", "16 plus");


        a.addContact("Иван", "Иванов", "3805088888888");
        a.addContact("Анна", "Смирнова", "3806399999999");
        a.addContact("Дмитрий", "Кузнецов", "380973333333");
        a.addContact("Елена", "Попова", "380674444444");
        a.addContact("Сергей", "Соколов", "380955555555");
        a.addContact("Ольга", "Лебедева", "380646666666");
        a.addContact("Алексей", "Козлов", "380939393933");
        a.addContact("Наталья", "Новикова", "380505050508");
        a.addContact("Михаил", "Морозов", "380507435005");
        a.addContact("Татьяна", "Волкова", "380509678546");


        System.out.println("Номер Анны Смирновой: " + a.findByName("Анна", "Смирнова"));


        System.out.println("По номеру 380505555555: " + a.findByNumber("380505555555"));

        a.printAllContacts();

        a.findByNumber("test");
        a.findByName("Комаров", "Сергей");

        iphone.addContact("Артём", "Зайцев", "380671112233");
        iphone.addContact("Мария", "Павлова", "380672223344");
        iphone.addContact("Максим", "Семёнов", "380673334455");
        iphone.addContact("Юлия", "Голубева", "380674445566");
        iphone.addContact("Артём", "Виноградов", "380675556677");
        iphone.addContact("Екатерина", "Богданова", "380676667788");
        iphone.addContact("Никита", "Воробьёв", "380677778899");
        iphone.addContact("Дарья", "Фёдорова", "380678889900");
        iphone.addContact("Роман", "Михайлов", "380679990011");
        iphone.addContact("Виктория", "Белова", "380671011121");

        System.out.println("\n=== Контакты Android ===");
        a.printAllContacts();

        System.out.println("\n=== Контакты iPhone ===");
        iphone.printAllContacts();


        iphone.findByName("Иван", "Иванов");
        a.findByName("Мария", "Павлова");
        a.findByNumber("12345678325");
        iphone.findByNumber("380671112233");


    }
}