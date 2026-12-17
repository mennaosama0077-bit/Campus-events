package state;                       // folder this file lives in
import model.Event;                  // types from the other package
import model.Participant;

public class OpenState implements EventState {
    @Override
    public String handleRegistration(Event event, Participant participant){
        if(event.getAvailableSeats() == 0) {
            return "No seats available.";
        }
        event.addParticipant(participant);
        event.refreshState();
        return participant.getName() + " registered for " + event.getTitle() + ".";
    }
 
    @Override
    public String getStatus() {
        return "OPEN";
    }
}