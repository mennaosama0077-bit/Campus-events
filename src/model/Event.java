package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import state.EventState;
import state.OpenState;
import strategy.OpenRegistrationPolicy;
import strategy.RegistrationPolicy;
import state.FullState;

public class Event {

    private String eventId;
    private String title;
    private LocalDate date;
    private int capacity;
    private boolean waitingListEnabled;
    private EventState state;
    private RegistrationPolicy policy;
    private Map<String, Participant> registeredParticipants;
    private Queue<Participant> waitingList;

    public Event(String eventId, String title, LocalDate date, int capacity) {
        this.eventId = eventId;
        this.title = title;
        this.date = date;
        this.capacity = capacity;
        this.waitingListEnabled = true;
        this.state = new OpenState();
        this.policy = new OpenRegistrationPolicy();
        this.registeredParticipants = new LinkedHashMap<>();
        this.waitingList = new LinkedList<>();
    }

    public int getAvailableSeats(){
        return capacity - registeredParticipants.size();        
    }                   
    public boolean isRegistered(String participantId){
        return registeredParticipants.containsKey(participantId);
    }
    public void addParticipant(Participant participant){
        registeredParticipants.put(participant.getParticipantId(), participant);
    }
    public void removeParticipant(Participant participant){
        registeredParticipants.remove(participant.getParticipantId());
    }

    // getters
    public String getEventId() { return eventId; }
    public String getTitle() { return title; }
    public LocalDate getDate() { return date; }
    public int getCapacity() { return capacity; }
    public boolean isWaitingListEnabled() { return waitingListEnabled; }
    public EventState getState() { return state; }
    public RegistrationPolicy getPolicy() { return policy; }

    // setters
    public void setState(EventState state) { this.state = state; }
    public void setPolicy(RegistrationPolicy policy) { this.policy = policy; }
    public void setWaitingListEnabled(boolean enabled) { this.waitingListEnabled = enabled; }

    //waiting list
    public void addToWaitingList(Participant participant) { waitingList.add(participant); }
    public Participant pollWaitingList() { return waitingList.poll(); } // removes the first
    public boolean hasWaitingParticipants() { return !waitingList.isEmpty(); }

    public boolean isWaiting(String participantId) {
        for (Participant p : waitingList) {          // check each one in line
            if (p.getParticipantId().equals(participantId)) {
                return true;
            }
        }
        return false;
    }

    // copies, so outsiders can't change the real lists
    public List<Participant> getRegisteredParticipants() {
        return new ArrayList<>(registeredParticipants.values());
    }
    public List<Participant> getWaitingList() {
        return new ArrayList<>(waitingList);
    }

    public void refreshState() {
        if(state.getStatus().equals("CLOSED")) {return;} 
        if (getAvailableSeats() == 0) {
            state = new FullState();
        } else {
            state = new OpenState();
        }
    }
}