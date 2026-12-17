package command;

import facade.CampusEventFacade;
import model.Event;

/**
 * Command that creates a new campus event.
 */
public class CreateEventCommand implements Command {

    private CampusEventFacade facade;
    private Event event;

    public CreateEventCommand(CampusEventFacade facade, Event event) {
        this.facade = facade;
        this.event = event;
    }

    @Override
    public String execute() {
        if (facade == null) {
            return "System facade is not initialized.";
        }
        return facade.createEvent(event);
    }
}
