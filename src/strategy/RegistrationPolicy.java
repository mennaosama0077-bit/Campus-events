package strategy;

import model.Participant;

/** Eligibility rule selected by an event. */
public interface RegistrationPolicy {
    boolean isEligible(Participant participant);
}
