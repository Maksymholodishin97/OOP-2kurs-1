package Prack3;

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
    public void showType() {
        System.out.println("Тип пристрою: Кнопковий телефон (" + brand + ")");
    }

    @Override
    public void charge() {
        battery = 100;
        System.out.println(brand + " заряджено до 100% через тонкий роз'єм.");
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