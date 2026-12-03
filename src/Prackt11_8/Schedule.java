package Prackt11_8;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Schedule {
    private List<Event> events = new ArrayList<>();

    public void addEvent(Event event) {
        events.add(event);
    }

    public List<Event> getEventsByDate(LocalDate date) {
        List<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (e.getDateTime().toLocalDate().equals(date)) {
                result.add(e);
            }
        }
        return result;
    }

    public void removePastEvents() {
        LocalDateTime now = LocalDateTime.now();
        Iterator<Event> iterator = events.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getDateTime().isBefore(now)) {
                iterator.remove();
            }
        }
    }

    public void printAllEvents() {
        if (events.isEmpty()) {
            System.out.println("Розклад порожній.");
            return;
        }
        for (Event e : events) {
            System.out.println(e);
        }
    }
}
