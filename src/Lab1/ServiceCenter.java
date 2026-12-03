package Lab1;

public class ServiceCenter {
    public void repairAndPay(Device device, PaymentMethod paymentMethod) {
        System.out.println("Прийнято в ремонт: " + device.getBrand() + " (заряд: " + device.getBattery() + "%)");

        device.setBattery(100);
        System.out.println("Ремонт завершено! Поточний заряд: " + device.getBattery() + "%");

        double cost = device.getRepairCost();
        paymentMethod.pay(cost);
        System.out.println("-----------------------------------");
    }
}