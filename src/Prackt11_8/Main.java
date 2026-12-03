package Prackt11_8;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Schedule schedule = new Schedule();

        schedule.addEvent(new Event("Лекція з ООП", LocalDateTime.of(2025, 11, 10, 10, 0), "Аудиторія 204"));
        schedule.addEvent(new Event("Здача практичної", LocalDateTime.of(2026, 12, 10, 12, 30), "Лабораторія 1"));
        schedule.addEvent(new Event("Зустріч групи", LocalDateTime.of(2026, 12, 10, 16, 0), "Актовий зал"));
        schedule.addEvent(new Event("Екзамен з ООП", LocalDateTime.of(2026, 12, 20, 9, 0), "Аудиторія 301"));

        System.out.println("--- Усі заходи ---");
        schedule.printAllEvents();

        LocalDate targetDate = LocalDate.of(2026, 12, 10);
        System.out.println("\n--- Заходи на 10.12.2026 ---");
        List<Event> filtered = schedule.getEventsByDate(targetDate);
        for (Event e : filtered) {
            System.out.println(e);
        }

        schedule.removePastEvents();
        System.out.println("\n--- Актуальні заходи (після видалення минулих) ---");
        schedule.printAllEvents();
    }
}
