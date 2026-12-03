package SOLID;

interface MessageSender {
    void send(String to, String message);
}

class EmailSender implements MessageSender {
    @Override
    public void send(String to, String message) {
        System.out.println("[Email] Кому: " + to + " | Текст: " + message);
    }
}

class TelegramSender implements MessageSender {
    @Override
    public void send(String to, String message) {
        System.out.println("[Telegram] Кому: " + to + " | Текст: " + message);
    }
}

class OrderService {
    private MessageSender sender;

    public OrderService(MessageSender sender) {
        this.sender = sender;
    }

    public void placeOrder(String client, String item) {
        System.out.println("Замовлення оформлено: " + item);
        sender.send(client, "Ваше замовлення '" + item + "' прийнято!");
    }
}

public class Task5_DIP {
    public static void main(String[] args) {
        OrderService emailOrder = new OrderService(new EmailSender());
        emailOrder.placeOrder("max@gmail.com", "Ноутбук");

        System.out.println("---");

        OrderService telegramOrder = new OrderService(new TelegramSender());
        telegramOrder.placeOrder("@max_dev", "Смартфон");
    }
}