package Prackt1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть марку телефону (одним словом): ");
        String brand = scanner.next();

        System.out.print("Введіть поточний заряд (0-100): ");
        int battery = scanner.nextInt();

        System.out.print("Швидкість зарядки (% за хвилину): ");
        int speed = scanner.nextInt();

        Phone myPhone = new Phone(brand, battery);
        Charger myCharger = new Charger(speed);

        System.out.println();
        myPhone.showStatus();

        int time = myCharger.calcMinutes(myPhone);
        System.out.println("Час до повної зарядки: приблизно " + time + " хв.");

        myCharger.chargeFor3Minutes(myPhone);

        scanner.close();
    }
}
