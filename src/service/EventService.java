package service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.Event;
import state.ClosedState;
import state.OpenState;
import strategy.RegistrationPolicy;

public class EventService {
    private Map<String, Event> events = new LinkedHashMap<>();

    public String createEvent(Event event) {
        if (event.getEventId().trim().isEmpty()) {
            return "Event ID cannot be empty.";
        }
        if (event.getTitle().trim().isEmpty()) {
            return "Title cannot be empty.";
        }
        if (event.getCapacity() <= 0) {
            return "Capacity must be greater than zero.";
        }
        if (events.containsKey(event.getEventId())) {
            return "Event ID already exists.";
        }
        events.put(event.getEventId(), event);
        return "Event created.";
    }

    public Event findEvent(String eventId) {
        return events.get(eventId);
    }

    public String closeRegistration(String eventId){
        Event event = findEvent(eventId);
        if (event == null) {
            return "Event not found.";
        }
        event.setState(new CloseStated());
        return "Registration closed.";
    }

    public List<Event> getAllEvents() {
        return new ArrayList<>(events.values());   // a copy
    }

    public String openRegistration(String eventId) {
        Event event = findEvent(eventId);
        if (event == null) {
            return "Event not found.";
        }
        event.setState(new OpenState());   // leave CLOSED first
        event.refreshState();              // becomes FULL if no seats
        return "Registration opened.";
    }

    public void changePolicy(String eventId, RegistrationPolicy policy) {
        Event event = findEvent(eventId);
        if (event != null) {
            event.setPolicy(policy);
        }
    }
}
