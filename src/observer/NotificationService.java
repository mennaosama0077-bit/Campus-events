package observer;

import model.Event;
import model.Participant;
import model.RegistrationChange;

public class NotificationService implements RegistrationObserver {
    @Override
    public void update(RegistrationChange change) {
        if (change == null) {
            return;
        }

        Event event = change.getEvent();
        String eventDescription = event.getTitle() + " (" + event.getEventId() + ")";

        // Capacity changes have no participant to address.
        if ("CAPACITY_CHANGED".equals(change.getAction())) {
            sendNotification("Capacity changed for " + eventDescription
                    + ". Available seats: " + event.getAvailableSeats() + ".");
            return;
        }

        Participant participant = change.getParticipant();
        if (participant == null) {
            return;
        }

        String message;
        switch (change.getAction()) {
            case "REGISTERED":
                message = "You are registered for " + eventDescription + ".";
                break;
            case "CANCELLED":
                message = "Your registration for " + eventDescription + " was cancelled.";
                break;
            case "WAITLISTED":
                message = "You joined the waiting list for " + eventDescription + ".";
                break;
            case "PROMOTED":
                message = "You moved from the waiting list to a confirmed place in "
                        + eventDescription + ".";
                break;
            default:
                return;
        }

        sendNotification("To " + participant.getName() + " (" + participant.getEmail()
                + "): " + message);
    }

    public void sendNotification(String message) {
        System.out.println("[Notification] " + message);
    }
}
