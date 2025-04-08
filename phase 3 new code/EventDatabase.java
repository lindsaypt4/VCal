import java.util.ArrayList;
import java.util.List;

public class EventDatabase {
    private List<Event> events = new ArrayList<>();

    public List<Event> getAllEvents() {
        return events;
    }

    public void addEvent(Event event) {
        events.add(event);
    }

    public List<Event> searchEventsByOrganization(String organization) {
        List<Event> filteredEvents = new ArrayList<>();
        for (Event event : events) {
            if (event.getOrganization().equalsIgnoreCase(organization)) {
                filteredEvents.add(event);
            }
        }
        return filteredEvents;
    }

    public List<Event> searchEventsByMonth(String month) {
        List<Event> filteredEvents = new ArrayList<>();
        for (Event event : events) {
            String eventMonth = event.getDate().split(" ")[0];  // Assuming format is "Month Day"
            if (eventMonth.equalsIgnoreCase(month)) {
                filteredEvents.add(event);
            }
        }
        return filteredEvents;
    }

    public List<Event> searchEventsByDay(String month, int day) {
        List<Event> filteredEvents = new ArrayList<>();
        for (Event event : events) {
            String[] dateParts = event.getDate().split(" ");
            String eventMonth = dateParts[0];  
            int eventDay = Integer.parseInt(dateParts[1]);

            if (eventMonth.equalsIgnoreCase(month) && eventDay == day) {
                filteredEvents.add(event);
            }
        }
        return filteredEvents;
    }
}
