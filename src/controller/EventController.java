package controller;

import command.*;
import facade.CampusEventFacade;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import model.*;
import strategy.*;
import view.ConsoleView;

public class EventController {
    private ConsoleView view;
    private CampusEventFacade facade;

    public EventController(ConsoleView view, CampusEventFacade facade) {
        this.view = view;
        this.facade = facade;
    }

    public void start() {
        int choice;
        do {
            view.displayMenu();
            choice = view.getChoice();
            handleChoice(choice);
        } while (choice != 0);
    }

    public void handleChoice(int choice) {
        switch (choice) {
            case 1 -> createEvent();
            case 2 -> viewEvents();
            case 3 -> searchEvent();
            case 4 -> viewEventDetails();
            case 5 -> addParticipant();
            case 6 -> viewParticipants();
            case 7 -> registerParticipant();
            case 8 -> cancelRegistration();
            case 9 -> viewWaitingList();
            case 10 -> viewRegisteredParticipants();
            case 11 -> changePolicy();
            case 12 -> closeRegistration();
            case 13 -> openRegistration();
            case 14 -> viewActivityLog();
            case 0 -> view.displayMessage("Goodbye!");
            default -> view.displayError("Invalid choice.");
        }
    }

    public String executeCommand(Command command) {
        return command.execute();
    }

    public void createEvent() {
        String id = view.getInput("Event ID: ");
        String title = view.getInput("Title: ");
        try {
            LocalDate date = LocalDate.parse(view.getInput("Date (yyyy-MM-dd): "));
            int capacity = Integer.parseInt(view.getInput("Capacity: "));
            Event event = new Event(id, title, date, capacity);
            view.displayMessage(executeCommand(new CreateEventCommand(facade, event)));
        } catch (DateTimeParseException e) {
            view.displayError("Invalid date.");
        } catch (NumberFormatException e) {
            view.displayError("Capacity must be a whole number.");
        }
    }

    public void viewEvents() {
        view.displayEvents(facade.getAllEvents());
    }

    public void searchEvent() {
        Event event = askForEvent();
        if (event != null) {
            view.displayEventDetails(event);
        }
    }

    public void viewEventDetails() {
        searchEvent();
    }

    public void addParticipant() {
        String id = view.getInput("Participant ID: ");
        String name = view.getInput("Name: ");
        String email = view.getInput("Email: ");
        String type = view.getInput("Type (STUDENT/STAFF): ").toUpperCase();
        try {
            Participant p = new Participant(id, name, email,
                    ParticipantType.valueOf(type));
            view.displayMessage(facade.addParticipant(p));
        } catch (IllegalArgumentException e) {
            view.displayError("Type must be STUDENT or STAFF.");
        }
    }

    public void viewParticipants() {
        view.displayParticipants(facade.getAllParticipants());
    }

    public void registerParticipant() {
        String participantId = view.getInput("Participant ID: ");
        String eventId = view.getInput("Event ID: ");
        view.displayMessage(executeCommand(
                new RegisterCommand(facade, participantId, eventId)));
    }

    public void cancelRegistration() {
        String participantId = view.getInput("Participant ID: ");
        String eventId = view.getInput("Event ID: ");
        view.displayMessage(executeCommand(
                new CancelCommand(facade, participantId, eventId)));
    }

    public void changePolicy() {
        Event event = askForEvent();
        if (event == null) {
            return;
        }
        String choice = view.getInput("1. Open  2. Students only: ");
        if (choice.equals("1")) {
            facade.changePolicy(event.getEventId(), new OpenRegistrationPolicy());
        } else if (choice.equals("2")) {
            facade.changePolicy(event.getEventId(), new StudentOnlyPolicy());
        } else {
            view.displayError("Invalid policy.");
            return;
        }
        view.displayMessage("Policy changed.");
    }

    public void closeRegistration() {
        String eventId = view.getInput("Event ID: ");
        view.displayMessage(executeCommand(new CloseEventCommand(facade, eventId)));
    }

    public void openRegistration() {
        String eventId = view.getInput("Event ID: ");
        view.displayMessage(facade.openRegistration(eventId));
    }

    public void viewWaitingList() {
        Event event = askForEvent();
        if (event != null) {
            view.displayWaitingList(facade.getWaitingList(event.getEventId()));
        }
    }

    public void viewRegisteredParticipants() {
        Event event = askForEvent();
        if (event != null) {
            view.displayParticipants(
                    facade.getRegisteredParticipants(event.getEventId()));
        }
    }

    public void viewActivityLog() {
        for (String log : facade.getActivityLogs()) {
            view.displayMessage(log);
        }
    }

    // private helper: ask for an ID and find the event
    private Event askForEvent() {
        Event event = facade.findEvent(view.getInput("Event ID: "));
        if (event == null) {
            view.displayError("Event not found.");
        }
        return event;
    }
}