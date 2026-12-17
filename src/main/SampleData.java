package main;

import facade.CampusEventFacade;
import model.Event;
import model.Participant;
import model.ParticipantType;

import java.time.LocalDate;

/**
 * Loads initial in-memory sample events and participants through the Facade.
 */
public class SampleData {

    public static void loadData(CampusEventFacade facade) {
        Event event1 = new Event(
            "E001",
            "AI Workshop",
            LocalDate.of(2026, 12, 20),
            2
        );

        Participant p1 = new Participant(
            "P001",
            "Ahmed",
            "ahmed@example.com",
            ParticipantType.STUDENT
        );

        Participant p2 = new Participant(
            "P002",
            "Sara",
            "sara@example.com",
            ParticipantType.STUDENT
        );

        Participant p3 = new Participant(
            "P003",
            "Omar",
            "omar@example.com",
            ParticipantType.STAFF
        );

        Participant p4 = new Participant(
            "P004",
            "Nour",
            "nour@example.com",
            ParticipantType.STUDENT
        );

        facade.createEvent(event1);
        facade.addParticipant(p1);
        facade.addParticipant(p2);
        facade.addParticipant(p3);
        facade.addParticipant(p4);
    }
}
