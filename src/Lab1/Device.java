package Lab1;

public abstract class Device {
    private String brand;
    private int battery;

    public Device(String brand, int battery) {
        this.brand = brand;
        setBattery(battery); // перевірка через сеттер
    }

    public String getBrand() {
        return brand;
    }

    public int getBattery() {
        return battery;
    }

    public void setBattery(int battery) {
        if (battery < 0) {
            this.battery = 0;
        } else if (battery > 100) {
            this.battery = 100;
        } else {
            this.battery = battery;
        }
    }

    public abstract double getRepairCost();
}