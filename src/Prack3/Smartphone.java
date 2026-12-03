package Prack3;

public class Smartphone extends Phone {
    int cameraMP;

    public Smartphone(String brand, int battery, int cameraMP) {
        super(brand, battery);
        this.cameraMP = cameraMP;
    }

    public void takePhoto() {
        System.out.println(brand + " робить фото на камеру " + cameraMP + " МП.");
    }

    @Override
    public void showType() {
        System.out.println("Тип пристрою: Смартфон (" + brand + ")");
    }

    @Override
    public void charge() {
        battery = 100;
        System.out.println(brand + " швидко заряджено до 100% через Type-C (Fast Charge).");
    }

    @Override
    public void showStatus() {
        super.showStatus();
        System.out.println("Камера: " + cameraMP + " МП");
    }

    @Override
    public void call() {
        System.out.println(brand + " здійснює відеодзвінок через інтернет.");
    }
}
