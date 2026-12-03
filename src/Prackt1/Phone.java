package Prackt1;

public class Phone {
    String brand; //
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
}
