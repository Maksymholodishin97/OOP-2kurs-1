package Prackt6;

import java.util.ArrayList;
import java.util.Iterator;

public class Library {
    private String name;
    private ArrayList<Book> books = new ArrayList<>();

    public Library(String name) {
        this.name = name;
    }

    // --- БАЗОВІ МЕТОДИ ---

    public Book findByInventoryNumber(int inventoryNumber) {
        for (Book b : books) {
            if (b.getInventoryNumber() == inventoryNumber) {
                return b;
            }
        }
        return null;
    }

    public boolean addBook(Book book) {
        if (findByInventoryNumber(book.getInventoryNumber()) != null) {
            System.out.println("Книга з інвентарним номером " + book.getInventoryNumber() + " вже є у бібліотеці");
            return false;
        }
        books.add(book);
        return true;
    }

    public boolean updateBookYear(int inventoryNumber, int newYear) {
        Book b = findByInventoryNumber(inventoryNumber);
        if (b == null) {
            System.out.println("Книгу з номером " + inventoryNumber + " не знайдено");
            return false;
        }
        b.setYear(newYear);
        return true;
    }

    public boolean removeByInventoryNumber(int inventoryNumber) {
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book b = iterator.next();
            if (b.getInventoryNumber() == inventoryNumber) {
                iterator.remove();
                return true;
            }
        }
        System.out.println("Книгу з номером " + inventoryNumber + " не знайдено для видалення");
        return false;
    }

    public void printAll() {
        System.out.println("Бібліотека \"" + name + "\", всього книг: " + books.size());
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public int size() {
        return books.size();
    }


    public boolean borrowBook(int inventoryNumber) {
        Book b = findByInventoryNumber(inventoryNumber);
        if (b == null) {
            System.out.println("Помилка: книгу #" + inventoryNumber + " не знайдено");
            return false;
        }
        if (b.isBorrowed()) {
            System.out.println("Книга \"" + b.getTitle() + "\" вже видана читачу");
            return false;
        }
        b.setBorrowed(true);
        System.out.println("Книгу \"" + b.getTitle() + "\" успішно видано читачу");
        return true;
    }

    public boolean returnBook(int inventoryNumber) {
        Book b = findByInventoryNumber(inventoryNumber);
        if (b == null) {
            System.out.println("Помилка: книгу #" + inventoryNumber + " не знайдено");
            return false;
        }
        if (!b.isBorrowed()) {
            System.out.println("Книга \"" + b.getTitle() + "\" і так знаходиться в бібліотеці");
            return false;
        }
        b.setBorrowed(false);
        System.out.println("Книгу \"" + b.getTitle() + "\" успішно повернуто");
        return true;
    }

    public ArrayList<Book> getBooksByAuthor(String author) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                result.add(b);
            }
        }
        return result;
    }

    public ArrayList<Book> getBooksPublishedBefore(int year) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getYear() < year) {
                result.add(b);
            }
        }
        return result;
    }

    public int countBooksByGenre(String genre) {
        int count = 0;
        for (Book b : books) {
            if (b.getGenre().equalsIgnoreCase(genre)) {
                count++;
            }
        }
        return count;
    }

    public ArrayList<Book> getBorrowedBooks() {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.isBorrowed()) {
                result.add(b);
            }
        }
        return result;
    }
}
