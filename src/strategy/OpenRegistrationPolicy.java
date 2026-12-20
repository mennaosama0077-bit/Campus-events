package strategy;

import model.Participant;

public class OpenRegistrationPolicy implements RegistrationPolicy {
    @Override
    public boolean isEligible(Participant participant) {
        return participant != null;
    }
}
