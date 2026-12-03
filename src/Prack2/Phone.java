package Prack2;

import java.util.Objects;

public class Phone {
    String brand;
    int battery;

    public Phone(String brand, int battery) {
        this.brand = brand;
        this.battery = battery;
    }

    public int getMissingBattery() {
        return 100 - battery;
    }

    public void showStatus() {
        System.out.println("Телефон: " + brand + ", заряд: " + battery + "%");
        if (battery < 20) {
            System.out.println("Увага! Низький заряд, підключіть зарядку.");
        } else {
            System.out.println("Заряду достатньо для роботи.");
        }
    }

    public void call() {
        System.out.println(brand + " здійснює звичайний дзвінок.");
    }


    @Override
    public String toString() {
        return "Phone{brand='" + brand + "', battery=" + battery + "%}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Phone phone = (Phone) o;
        return battery == phone.battery && Objects.equals(brand, phone.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, battery);
    }
}
