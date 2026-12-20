package observer;

import java.util.ArrayList;
import java.util.List;
import model.RegistrationChange;

public class ActivityLogger implements RegistrationObserver {
    private List<String> logs = new ArrayList<>();

    @Override
    public void update(RegistrationChange change) {
        if (change == null) {
            return;
        }

        String entry = change.getTimestamp() + " | " + change.getAction()
                + " | " + change.getEvent().getEventId();
        if (change.getParticipant() != null) {
            entry += " | " + change.getParticipant().getParticipantId();
        }
        logs.add(entry);
    }

    public List<String> getLogs() {
        // Callers cannot change the logger's internal collection.
        return new ArrayList<>(logs);
    }

    public void clearLogs() {
        logs.clear();
    }
}
