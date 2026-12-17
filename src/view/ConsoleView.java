package view;

import java.util.List;
import java.util.Scanner;
import model.Event;
import model.Participant;

public class ConsoleView {

    private Scanner scanner = new Scanner(System.in);

    public void displayMenu() {
        System.out.println("\n --- CAMPUS EVENT MANAGEMENT SYSTEM ---");
        String[] options = {"Create Event", "View All Events", "Search Event",
            "View Event Details", "Add Participant", "View Participants",
            "Register for Event", "Cancel Registration", "View Waiting List",
            "View Registered Participants", "Change Registration Policy",
            "Close Registration", "Open Registration", "View Activity Log"};
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        System.out.println("0. Exit");
    }

    public String getInput(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    public int getChoice() {
        try {
            return Integer.parseInt(getInput("Choice: "));
        } catch (NumberFormatException e) {
            return -1;                      // not a number
        }
    }

    public void displayEvents(List<Event> events) {
        if (events.isEmpty()) {
            displayMessage("No events.");
        }
        for (Event event : events) {
            displayEventDetails(event);
        }
    }

    public void displayEventDetails(Event event) {
        System.out.println(event.getEventId() + " | " + event.getTitle()
                + " | " + event.getDate()
                + " | seats: " + event.getAvailableSeats() + "/" + event.getCapacity()
                + " | " + event.getState().getStatus());
    }

    public void displayParticipants(List<Participant> participants) {
        if (participants.isEmpty()) {
            displayMessage("No participants.");
        }
        for (Participant p : participants) {
            System.out.println(p.getParticipantId() + " | " + p.getName()
                    + " | " + p.getType());
        }
    }

    public void displayWaitingList(List<Participant> participants) {
        displayMessage("Waiting list (first in line at the top):");
        displayParticipants(participants);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayError(String error) {
        System.out.println("ERROR: " + error);
    }
}