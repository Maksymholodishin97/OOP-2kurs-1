package Prack2;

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
    public void showStatus() {
        super.showStatus();
        System.out.println("Камера: " + cameraMP + " МП");
    }

    @Override
    public void call() {
        System.out.println(brand + " здійснює відеодзвінок через інтернет.");
    }
}
