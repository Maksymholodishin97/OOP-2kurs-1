package Prackt8;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void checkQuantity(int quantity, int stock) throws OutOfStockException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Кількість товару має бути більшою за 0. Уведено: " + quantity);
        }
        if (quantity > stock) {
            throw new OutOfStockException("Недостатньо товару на складі! Доступно: " + stock + " шт., запитано: " + quantity + " шт.");
        }
    }

    public static void main(String[] args) {
        String productName = "Навушники";
        double price = 800.0;
        int stock = 10;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Товар: " + productName + " | Ціна: " + price + " грн | На складі: " + stock + " шт.");

        try {
            System.out.print("Введіть кількість товару для замовлення: ");
            int quantity = scanner.nextInt();

            checkQuantity(quantity, stock);

            double total = quantity * price;
            System.out.println("Замовлення успішно оформлено!");
            System.out.println("До сплати: " + total + " грн.");

        } catch (OutOfStockException e) {
            System.out.println("Помилка наявності: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка введення: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Помилка: потрібно ввести ціле число!");
        } finally {
            scanner.close();
            System.out.println("Роботу програми завершено.");
        }
    }
}
