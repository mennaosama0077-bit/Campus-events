package command;

import facade.CampusEventFacade;

/**
 * Command that cancels an existing event registration for a participant.
 */
public class CancelCommand implements Command {

    private CampusEventFacade facade;
    private String participantId;
    private String eventId;

    public CancelCommand(CampusEventFacade facade,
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
        return facade.cancel(participantId, eventId);
    }
}
