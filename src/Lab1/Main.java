package Lab1;

public class Main {
    public static void main(String[] args) {
        ServiceCenter center = new ServiceCenter();

        Device[] devices = {
                new Smartphone("Samsung", 15, 108),
                new Laptop("Asus", 40, 16)
        };

        PaymentMethod card = new CardPayment();
        PaymentMethod cash = new CashPayment();

        center.repairAndPay(devices[0], card);
        center.repairAndPay(devices[1], cash);
    }
}