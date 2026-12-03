package Prack3;

import java.util.Objects;

public class Phone extends Device implements Chargeable {
    int battery;

    public Phone(String brand, int battery) {
        super(brand); // передаємо brand у батьківський абстрактний клас Device
        this.battery = battery;
    }

    // Реалізація абстрактного методу з Device
    @Override
    public void showType() {
        System.out.println("Тип пристрою: Звичайний телефон (" + brand + ")");
    }

    // Реалізація методу з інтерфейсу Chargeable
    @Override
    public void charge() {
        battery = 100;
        System.out.println(brand + " заряджено до 100% через стандартний кабель.");
    }

    // Методи з 1-ї та 2-ї практичних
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