package service;

import java.util.ArrayList;
import java.util.List;
import model.Event;
import model.Participant;
import model.RegistrationChange;
import observer.RegistrationObserver;

public class RegistrationService {
    private List<RegistrationObserver> observers = new ArrayList<>();

    public RegistrationService() {
    }

    public String register(Event event, Participant participant) {
        if (!validateRegistration(event, participant)) {
            if (event == null) {
                return "Event not found.";
            }
            if (participant == null) {
                return "Participant not found.";
            }
            if (event.isRegistered(participant.getParticipantId())) {
                return "Participant is already registered for this event.";
            }
            if (event.isWaiting(participant.getParticipantId())) {
                return "Participant is already on the waiting list.";
            }
            if (event.getPolicy() == null) {
                return "Registration policy is not configured.";
            }
            return "Participant is not eligible under the event's registration policy.";
        }

        // The State owns insertion; do not add the participant a second time.
        event.refreshState();
        String result = event.getState().handleRegistration(event, participant);

        // Inspect membership, rather than depending on another member's message text.
        if (event.isRegistered(participant.getParticipantId())) {
            event.refreshState();
            notifyObservers(new RegistrationChange(event, participant, "REGISTERED"));
        } else if (event.isWaiting(participant.getParticipantId())) {
            event.refreshState();
            notifyObservers(new RegistrationChange(event, participant, "WAITLISTED"));
        }
        return result;
    }

    public String cancel(Event event, Participant participant) {
        if (event == null) {
            return "Event not found.";
        }
        if (participant == null) {
            return "Participant not found.";
        }
        if (!event.isRegistered(participant.getParticipantId())) {
            return "Participant is not registered for this event.";
        }

        event.removeParticipant(participant);
        event.refreshState();
        notifyObservers(new RegistrationChange(event, participant, "CANCELLED"));
        promoteFromWaitingList(event);
        return "Registration cancelled successfully.";
    }

    public void addObserver(RegistrationObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(RegistrationObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(RegistrationChange change) {
        // A callback may subscribe or unsubscribe without disrupting this delivery.
        for (RegistrationObserver observer : new ArrayList<>(observers)) {
            observer.update(change);
        }
    }

    private void promoteFromWaitingList(Event event) {
        while (event.getAvailableSeats() > 0 && event.hasWaitingParticipants()
                && "OPEN".equals(event.getState().getStatus())) {
            if (event.getPolicy() == null) {
                return;
            }

            Participant nextParticipant = null;
            List<Participant> waitingParticipants = event.getWaitingList();
            for (Participant participant : waitingParticipants) {
                if (event.getPolicy().isEligible(participant)) {
                    nextParticipant = participant;
                    break;
                }
            }

            // A bounded scan prevents an endless loop when nobody is eligible.
            if (nextParticipant == null) {
                return;
            }

            // Rebuild exactly one queue cycle, omitting only the promoted ID.
            // This preserves the order of ALL remaining participants, including
            // temporarily ineligible participants before the selected person.
            for (int i = 0; i < waitingParticipants.size(); i++) {
                Participant participant = event.pollWaitingList();
                if (!participant.getParticipantId().equals(nextParticipant.getParticipantId())) {
                    event.addToWaitingList(participant);
                }
            }

            event.addParticipant(nextParticipant);
            event.refreshState();
            notifyObservers(new RegistrationChange(event, nextParticipant, "PROMOTED"));
        }
    }

    private boolean validateRegistration(Event event, Participant participant) {
        return event != null
                && participant != null
                && !event.isRegistered(participant.getParticipantId())
                && !event.isWaiting(participant.getParticipantId())
                && event.getPolicy() != null
                && event.getPolicy().isEligible(participant);
    }
}
