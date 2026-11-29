package org.prog.HW_8;




import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        String[] colors = {"black", "white", "blue", "red", "green", "gold"};
        String[] models = {"Sony", "Samsung", "Nokia", "Xiaomi", "Redmi", "Motorola"};
        Random random = new Random();

        List<Android> androids = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            androids.add(new Android());
            androids.get(i).color = colors[random.nextInt(colors.length)];
            androids.get(i).model = models[random.nextInt(models.length)];
        }

        int index = 0;
        for (Android a : androids) {
            System.out.println(index + ": " + a.color + " " + a.model);
            index++;
        }

        boolean found = false;
        for (int i = 0; i < androids.size(); i++) {
            for (int j = i + 1; j < androids.size(); j++) {
                Android x = androids.get(i);
                Android y = androids.get(j);
                if (x.equals(y)) {
                    System.out.println(i + " и " + j + " equals, hashCode: "
                            + x.hashCode() + " и " + y.hashCode());
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("no matches among the phones");
        }

        try {
            Android a = androids.get(10);
            System.out.println("Телефон найден: " + a.color + " " + a.model);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            System.out.println("Have a good day!");
        }
    }
}