package strategy;

import model.Participant;
import model.ParticipantType;

public class StudentOnlyPolicy implements RegistrationPolicy {
    @Override
    public boolean isEligible(Participant participant) {
        return participant != null && participant.getType() == ParticipantType.STUDENT;
    }
}
