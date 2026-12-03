package Prackt6;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Library library = new Library("Наукова бібліотека ЛДУБЖД");

        library.addBook(new Book(101, "Кобзар", "Тарас Шевченко", 1840, "Поезія", false));
        library.addBook(new Book(102, "Тіні забутих предків", "Михайло Коцюбинський", 1911, "Повість", true));
        library.addBook(new Book(103, "Захар Беркут", "Іван Франко", 1883, "Історичний роман", false));
        library.addBook(new Book(104, "Лісова пісня", "Леся Українка", 1911, "Драма", true));
        library.addBook(new Book(105, "Тигролови", "Іван Багряний", 1944, "Пригоди", false));
        library.addBook(new Book(106, "Гайдамаки", "Тарас Шевченко", 1841, "Поезія", false));
        library.addBook(new Book(107, "Head First Java", "Кеті Сьєрра", 2012, "Програмування", true));
        library.addBook(new Book(108, "Чистий код", "Роберт Мартін", 2008, "Програмування", false));

        library.addBook(new Book(103, "Дублікат", "Автор", 2000, "Роман", false));

        System.out.println("\n--- Усі книги ---");
        library.printAll();

        System.out.println("\n--- Пошук та редагування ---");
        System.out.println("Пошук #105: " + library.findByInventoryNumber(105));
        library.updateBookYear(105, 1946);   // коректна зміна
        library.updateBookYear(105, 2099);   // некоректний рік
        library.updateBookYear(999, 2000);   // неіснуюча книга

        System.out.println("\n--- Видача та повернення ---");
        library.borrowBook(101); // успішна видача
        library.borrowBook(101); // вже видана
        library.returnBook(102); // успішне повернення
        library.returnBook(103); // і так у бібліотеці

        System.out.println("\n--- Книги Тараса Шевченка ---");
        ArrayList<Book> shevchenkoBooks = library.getBooksByAuthor("Тарас Шевченко");
        for (Book b : shevchenkoBooks) {
            System.out.println(b);
        }

        System.out.println("\n--- Книги, видані раніше 1900 року ---");
        ArrayList<Book> oldBooks = library.getBooksPublishedBefore(1900);
        for (Book b : oldBooks) {
            System.out.println(b);
        }

        System.out.println("\n--- Підрахунок за жанром ---");
        System.out.println("Кількість книг жанру 'Програмування': " + library.countBooksByGenre("Програмування"));

        System.out.println("\n--- Книги у читачів ---");
        ArrayList<Book> borrowed = library.getBorrowedBooks();
        for (Book b : borrowed) {
            System.out.println(b);
        }

        System.out.println("\n--- Видалення книги #108 ---");
        if (library.removeByInventoryNumber(108)) {
            System.out.println("Книгу #108 видалено. Залишилось книг: " + library.size());
        }
        library.removeByInventoryNumber(777);
    }
}
