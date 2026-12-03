package Prackt11_7;

import java.util.ArrayList;
import java.util.List;

// 1. Клас Product (назва і ціна)
class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + price + " грн)";
    }
}

// 2. Клас-контейнер зі списком продуктів та синхронізованою покупкою
class ShopCart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public synchronized void buyProduct(String customerName, String productName) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getName().equalsIgnoreCase(productName)) {
                Product bought = products.remove(i);
                System.out.println(customerName + " успішно купив: " + bought);
                return;
            }
        }
        System.out.println(customerName + " хотів купити '" + productName + "', але товару вже немає!");
    }

    public void printRemaining() {
        System.out.println("\n--- Залишок у корзині ---");
        if (products.isEmpty()) {
            System.out.println("Корзина порожня.");
        } else {
            for (Product p : products) {
                System.out.println(p);
            }
        }
    }
}

// 3. Клас-потік (Покупець)
class Customer extends Thread {
    private String customerName;
    private ShopCart cart;
    private String[] wishlist;

    public Customer(String customerName, ShopCart cart, String[] wishlist) {
        this.customerName = customerName;
        this.cart = cart;
        this.wishlist = wishlist;
    }

    @Override
    public void run() {
        for (String item : wishlist) {
            cart.buyProduct(customerName, item);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ShopCart cart = new ShopCart();
        cart.addProduct(new Product("Ноутбук", 25000));
        cart.addProduct(new Product("Мишка", 800));
        cart.addProduct(new Product("Клавіатура", 1500));
        cart.addProduct(new Product("Навушники", 2200));
        cart.addProduct(new Product("Монітор", 9000));

        Customer c1 = new Customer("Максим", cart, new String[]{"Ноутбук", "Мишка"});
        Customer c2 = new Customer("Олена", cart, new String[]{"Ноутбук", "Навушники"});
        Customer c3 = new Customer("Андрій", cart, new String[]{"Клавіатура", "Мишка"});

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        cart.printRemaining();
    }
}
