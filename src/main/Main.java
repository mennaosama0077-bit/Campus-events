package main;

import controller.EventController;
import facade.CampusEventFacade;
import observer.ActivityLogger;
import observer.NotificationService;
import service.EventService;
import service.ParticipantService;
import service.RegistrationService;
import view.ConsoleView;

/**
 * Application entry point that wires services, observers, facade, and MVC.
 */
public class Main {

    public static void main(String[] args) {

        EventService eventService = new EventService();
        ParticipantService participantService = new ParticipantService();
        RegistrationService registrationService = new RegistrationService();

        ActivityLogger activityLogger = new ActivityLogger();
        NotificationService notificationService = new NotificationService();

        registrationService.addObserver(activityLogger);
        registrationService.addObserver(notificationService);

        CampusEventFacade facade = new CampusEventFacade(
            eventService,
            participantService,
            registrationService,
            activityLogger
        );

        ConsoleView view = new ConsoleView();
        EventController controller = new EventController(view, facade);

        SampleData.loadData(facade);

        controller.start();
    }
}
