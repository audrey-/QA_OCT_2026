package org.prog.HW_7;

//TODO: Android and Apple phones:
//TODO: - add String color and String model
//TODO: - write equals and hash code that will check model and color
//TODO: * - do it using abstract class


public class Main {
    public static void main(String[] args) {

        Apple apple16_1 = new Apple("white", "16");
        Android nokia = new Android("blue", "3220");
        Apple apple16 = new Apple("white", "16");
        Apple apple17 = new Apple("blue", "17");

System.out.println("Цвет телефона - " + apple16_1.color);
System.out.println("Цвет телефона - " + apple16.color);


apple16_1.equalsColor(apple16);

        System .out.println(apple16_1.hashCode());
        System .out.println(apple16.hashCode());

apple16_1.equalsHashCode(apple16);

        System.out.println("Модель телефона - " + apple16_1.model);
        System.out.println("Модель телефона - " + apple16.model);

        apple16_1.equalsModel(apple16);


        System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");

        System.out.println("Цвет телефона - " + nokia.color);
        System.out.println("Цвет телефона - " + apple17.color);

        nokia.equalsColor(apple17);

        System .out.println(nokia.hashCode());
        System .out.println(apple17.hashCode());

        nokia.equalsHashCode(apple17);

        System.out.println("Модель телефона - " + nokia.model);
        System.out.println("Модель телефона - " + apple17.model);

        nokia.equalsModel(apple17);

        System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");

        System.out.println(apple16_1.equals(apple16));
        System.out.println(nokia.equals(apple17));

    }

}