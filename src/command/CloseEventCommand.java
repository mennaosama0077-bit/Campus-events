package command;

import facade.CampusEventFacade;

/**
 * Command that closes registration for an existing event.
 */
public class CloseEventCommand implements Command {

    private CampusEventFacade facade;
    private String eventId;

    public CloseEventCommand(CampusEventFacade facade, String eventId) {
        this.facade = facade;
        this.eventId = eventId;
    }

    @Override
    public String execute() {
        if (facade == null) {
            return "System facade is not initialized.";
        }
        return facade.closeRegistration(eventId);
    }
}
