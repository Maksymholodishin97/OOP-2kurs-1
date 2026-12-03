package Prackt1;

public class Charger {
    int speed;

    public Charger(int speed) {
        this.speed = speed;
    }

    public int calcMinutes(Phone phone) {
        int missing = phone.getMissingBattery();
        return missing / speed;
    }

    public void chargeFor3Minutes(Phone phone) {
        System.out.println("\nПідключили зарядку (" + speed + "% за хв):");

        for (int i = 1; i <= 3; i++) {
            phone.battery = phone.battery + speed;

            // Щоб заряд не перевищив 100%
            if (phone.battery > 100) {
                phone.battery = 100;
            }

            System.out.println("Хвилина " + i + ": заряд став " + phone.battery + "%");
        }
    }
}
