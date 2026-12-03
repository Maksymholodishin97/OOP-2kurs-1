package Prack3;

public abstract class Device {
    String brand;
    boolean isTurnedOn; // нове поле: чи увімкнений пристрій

    public Device(String brand) {
        this.brand = brand;
        this.isTurnedOn = false;
    }

    public void turnOn() {
        isTurnedOn = true;
        System.out.println(brand + " увімкнено.");
    }

    public abstract void showType();
}