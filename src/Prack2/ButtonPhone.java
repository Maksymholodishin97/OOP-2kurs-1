package Prack2;

public class ButtonPhone extends Phone {
    boolean hasFlashlight;

    public ButtonPhone(String brand, int battery, boolean hasFlashlight) {
        super(brand, battery);
        this.hasFlashlight = hasFlashlight;
    }

    public void useFlashlight() {
        if (hasFlashlight) {
            System.out.println(brand + " увімкнув ліхтарик.");
        } else {
            System.out.println("У " + brand + " немає ліхтарика.");
        }
    }

    @Override
    public void showStatus() {
        super.showStatus();
        System.out.println("Наявність ліхтарика: " + hasFlashlight);
    }

    @Override
    public void call() {
        System.out.println(brand + " дзвонить по мобільній мережі (кнопковий режим).");
    }
}
