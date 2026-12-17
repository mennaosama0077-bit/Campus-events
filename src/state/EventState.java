package state;                       // folder this file lives in
import model.Event;                  // types from the other package
import model.Participant;

public interface EventState {
    // "Someone wants to join: what happens?" Returns a message.
    String handleRegistration(Event event, Participant participant);

    // "What are you called?" OPEN, FULL or CLOSED
    String getStatus();
}