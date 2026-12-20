package facade;

import model.Event;
import model.Participant;
import observer.ActivityLogger;
import service.EventService;
import service.ParticipantService;
import service.RegistrationService;
import strategy.RegistrationPolicy;

import java.util.ArrayList;
import java.util.List;

/**
 * Facade providing a unified, simplified interface over EventService,
 * ParticipantService, RegistrationService, and ActivityLogger.
 */
public class CampusEventFacade {

    private EventService eventService;
    private ParticipantService participantService;
    private RegistrationService registrationService;
    private ActivityLogger activityLogger;

    public CampusEventFacade(EventService eventService,
                             ParticipantService participantService,
                             RegistrationService registrationService,
                             ActivityLogger activityLogger) {
        this.eventService = eventService;
        this.participantService = participantService;
        this.registrationService = registrationService;
        this.activityLogger = activityLogger;
    }

    public String createEvent(Event event) {
        return eventService.createEvent(event);
    }

    public String addParticipant(Participant participant) {
        return participantService.addParticipant(participant);
    }

    /**
     * Resolves participant and event by ID before delegating registration
     * to RegistrationService.
     */
    public String register(String participantId, String eventId) {
        Participant participant = participantService.findParticipant(participantId);
        Event event = eventService.findEvent(eventId);

        if (participant == null) {
            return "Participant not found.";
        }

        if (event == null) {
            return "Event not found.";
        }

        return registrationService.register(event, participant);
    }

    /**
     * Resolves participant and event by ID before delegating cancellation
     * to RegistrationService.
     */
    public String cancel(String participantId, String eventId) {
        Participant participant = participantService.findParticipant(participantId);
        Event event = eventService.findEvent(eventId);

        if (participant == null) {
            return "Participant not found.";
        }

        if (event == null) {
            return "Event not found.";
        }

        return registrationService.cancel(event, participant);
    }

    public Event findEvent(String eventId) {
        return eventService.findEvent(eventId);
    }

    public Participant findParticipant(String participantId) {
        return participantService.findParticipant(participantId);
    }

    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    public List<Participant> getAllParticipants() {
        return participantService.getAllParticipants();
    }

    public List<Participant> getWaitingList(String eventId) {
        Event event = eventService.findEvent(eventId);
        if (event == null) {
            return new ArrayList<>();
        }
        return event.getWaitingList();
    }

    public List<Participant> getRegisteredParticipants(String eventId) {
        Event event = eventService.findEvent(eventId);
        if (event == null) {
            return new ArrayList<>();
        }
        return event.getRegisteredParticipants();
    }

    public String closeRegistration(String eventId) {
        return eventService.closeRegistration(eventId);
    }

    public String openRegistration(String eventId) {
        return eventService.openRegistration(eventId);
    }

    public void changePolicy(String eventId, RegistrationPolicy policy) {
        eventService.changePolicy(eventId, policy);
    }

    public List<String> getActivityLogs() {
        return activityLogger.getLogs();
    }
}
