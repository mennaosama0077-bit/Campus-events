package state;                       // folder this file lives in
import model.Event;                  // types from the other package
import model.Participant;

public class FullState implements EventState {
    @Override
    public String handleRegistration(Event event, Participant participant){
        if(event.isWaitingListEnabled()){
            event.addToWaitingList(participant);
            return participant.getName() + " added to the waiting list.";
        }
        return "Event is full";
    }
    
    @Override
    public String getStatus() {
        return "FULL";
    }
}
