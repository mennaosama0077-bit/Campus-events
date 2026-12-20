package model;

import java.time.LocalDateTime;

/** Describes one successful registration-related change. */
public class RegistrationChange {
    private Event event;
    private Participant participant;
    private String action;
    private LocalDateTime timestamp;

    public RegistrationChange(Event event, Participant participant, String action) {
        if (event == null) {
            throw new IllegalArgumentException("Event is required.");
        }
        if (!"REGISTERED".equals(action) && !"CANCELLED".equals(action)
                && !"WAITLISTED".equals(action) && !"PROMOTED".equals(action)
                && !"CAPACITY_CHANGED".equals(action)) {
            throw new IllegalArgumentException("Invalid registration action.");
        }
        if (participant == null && !"CAPACITY_CHANGED".equals(action)) {
            throw new IllegalArgumentException("Participant is required for this action.");
        }
        this.event = event;
        this.participant = participant;
        this.action = action;
        this.timestamp = LocalDateTime.now();
    }

    public Event getEvent() {
        return event;
    }

    public Participant getParticipant() {
        return participant;
    }

    public String getAction() {
        return action;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
