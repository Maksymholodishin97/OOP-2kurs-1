package Lab1;

public class CashPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Оплачено " + amount + " грн готівкою в касі.");
    }
}