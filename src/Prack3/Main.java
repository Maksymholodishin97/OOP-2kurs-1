package Prack3;

public class Main {
    public static void main(String[] args) {
        Phone basePhone = new Phone("Motorola", 50);
        Smartphone smartphone = new Smartphone("Samsung", 15, 108);
        ButtonPhone buttonPhone = new ButtonPhone("Nokia", 40, true);

        System.out.println("--- Базовий телефон ---");
        basePhone.turnOn();
        basePhone.showType();
        basePhone.charge();

        System.out.println("\n--- Смартфон ---");
        smartphone.turnOn();
        smartphone.showType();
        smartphone.charge();
        smartphone.takePhoto();

        System.out.println("\n--- Кнопковий телефон ---");
        buttonPhone.turnOn();
        buttonPhone.showType();
        buttonPhone.charge();
        buttonPhone.useFlashlight();
    }
}
