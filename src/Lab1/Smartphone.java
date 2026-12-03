package Lab1;

public class Smartphone extends Device {
    private int cameraMP;

    public Smartphone(String brand, int battery, int cameraMP) {
        super(brand, battery);
        this.cameraMP = cameraMP;
    }

    public int getCameraMP() {
        return cameraMP;
    }

    @Override
    public double getRepairCost() {
        return 1200.0; // базова ціна ремонту смартфона
    }
}