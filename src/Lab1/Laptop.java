package Lab1;

public class Laptop extends Device {
    private int ramGB;

    public Laptop(String brand, int battery, int ramGB) {
        super(brand, battery);
        this.ramGB = ramGB;
    }

    public int getRamGB() {
        return ramGB;
    }

    @Override
    public double getRepairCost() {
        return 2500.0; // базова ціна ремонту ноутбука
    }
}