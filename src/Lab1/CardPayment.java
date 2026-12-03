package Lab1;

public class CardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Оплачено " + amount + " грн банківською карткою.");
    }
}