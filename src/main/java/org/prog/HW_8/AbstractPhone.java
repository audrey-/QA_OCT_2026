package org.prog.HW_8;
import java.util.Objects;

public abstract class AbstractPhone {
    public String color;
    public String model;

    AbstractPhone(String color, String model) {
        this.color = color;
        this.model = model;
    }
    AbstractPhone() {

    }


    public void equalsColor(Object obj) {
        if (obj instanceof AbstractPhone) {
            AbstractPhone phone = (AbstractPhone) obj;
            if (phone.color.equals(this.color)) {
                System.out.println("Цвет телефонов совпадает - " + this.color);
            } else {
                System.out.println("Цвет телефонов не совпадает");
            }
        } else {
            System.out.println("Цвет телефонов не совпадает");
        }
    }

    public void equalsModel(Object obj) {
        if (obj instanceof AbstractPhone) {
            AbstractPhone phone = (AbstractPhone) obj;
            if (phone.model.equals(this.model)) {
                System.out.println("Модель телефонов совпадает - " + this.model);
            } else {
                System.out.println("Модель телефонов не совпадает");
            }
        } else {
            System.out.println("Модель телефонов не совпадает");
        }
    }
    @Override
    public int hashCode() {
        return Objects.hash(color, model);
    }


    @Override
    public boolean equals(Object obj) {
        if (obj instanceof AbstractPhone) {
            AbstractPhone phone = (AbstractPhone) obj;
            return phone.color.equals(this.color) && phone.model.equals(this.model);
        }
        return false;
    }

    public void equalsHashCode(Object obj) {
        if (obj instanceof AbstractPhone) {
            AbstractPhone phone = (AbstractPhone) obj;
            if (phone.hashCode() == this.hashCode()) {
                System.out.println("Хеш код телефонов совпадает");
            } else {
                System.out.println("Хеш код телефонов не совпадает");
            }
        } else {
            System.out.println("Хеш код телефонов не совпадает");
        }
    }
}