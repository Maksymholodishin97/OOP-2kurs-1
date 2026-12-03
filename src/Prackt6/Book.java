package Prackt6;

public class Book {
    private int inventoryNumber;
    private String title;
    private String author;
    private int year;
    private String genre;
    private boolean isBorrowed; // true - видана читачу, false - у бібліотеці

    public Book(int inventoryNumber, String title, String author, int year, String genre, boolean isBorrowed) {
        setInventoryNumber(inventoryNumber);
        setTitle(title);
        setAuthor(author);
        setYear(year);
        setGenre(genre);
        this.isBorrowed = isBorrowed;
    }

    public int getInventoryNumber() {
        return inventoryNumber;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public String getGenre() {
        return genre;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setInventoryNumber(int inventoryNumber) {
        if (inventoryNumber <= 0) {
            System.out.println("Помилка: інвентарний номер має бути більшим за 0");
            return;
        }
        this.inventoryNumber = inventoryNumber;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Помилка: назва книги не може бути порожньою");
            return;
        }
        this.title = title;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            System.out.println("Помилка: автор не може бути порожнім");
            return;
        }
        this.author = author;
    }

    public void setYear(int year) {
        if (year < 1450 || year > 2026) {
            System.out.println("Помилка: некоректний рік видання (" + year + ")");
            return;
        }
        this.year = year;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            System.out.println("Помилка: жанр не може бути порожнім");
            return;
        }
        this.genre = genre;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    @Override
    public String toString() {
        String status = isBorrowed ? "видана читачу" : "в наявності";
        return "#" + inventoryNumber + " \"" + title + "\" — " + author
                + " (" + year + ", " + genre + ") | Статус: " + status;
    }
}
