package command;

import facade.CampusEventFacade;

/**
 * Command that registers a participant for a campus event.
 */
public class RegisterCommand implements Command {

    private CampusEventFacade facade;
    private String participantId;
    private String eventId;

    public RegisterCommand(CampusEventFacade facade,
                           String participantId,
                           String eventId) {
        this.facade = facade;
        this.participantId = participantId;
        this.eventId = eventId;
    }

    @Override
    public String execute() {
        if (facade == null) {
            return "System facade is not initialized.";
        }
        return facade.register(participantId, eventId);
    }
}
