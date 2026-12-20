package state;
import model.Event;
import model.Participant;

public class ClosedState implements EventState {
    @Override
    public String handleRegistration(Event event, Participant participant) {
        // change nothing: no seat, no waiting list
        return "Registration is closed for " + event.getTitle() + ".";
    }

    @Override
    public String getStatus() {
        return "CLOSED";
    }
}