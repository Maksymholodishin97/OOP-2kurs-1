package Prack2;

public class Main {
    public static void main(String[] args) {
        Phone basePhone = new Phone("Motorola", 50);
        Phone basePhoneCopy = new Phone("Motorola", 50);
        Smartphone smartphone = new Smartphone("Samsung", 15, 108);
        ButtonPhone buttonPhone = new ButtonPhone("Nokia", 95, true);
        Charger charger = new Charger(10);

        // Перевірка 1-ї практичної (робота з Charger)
        System.out.println("--- Перевірка зарядки ---");
        smartphone.showStatus();
        System.out.println("Час до повної зарядки: ~" + charger.calcMinutes(smartphone) + " хв.");
        charger.chargeFor3Minutes(smartphone);

        System.out.println("\n--- Базовий телефон ---");
        basePhone.showStatus();
        basePhone.call();

        System.out.println("\n--- Смартфон ---");
        smartphone.call();
        smartphone.takePhoto();

        System.out.println("\n--- Кнопковий телефон ---");
        buttonPhone.showStatus();
        buttonPhone.call();
        buttonPhone.useFlashlight();

        System.out.println("\n--- Методи класу Object ---");
        System.out.println("toString(): " + basePhone);
        System.out.println("equals(): " + basePhone.equals(basePhoneCopy));
        System.out.println("hashCode() 1: " + basePhone.hashCode());
        System.out.println("hashCode() 2: " + basePhoneCopy.hashCode());
    }
}
