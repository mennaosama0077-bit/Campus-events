package observer;

import model.RegistrationChange;

/** Receives successful changes published by RegistrationService. */
public interface RegistrationObserver {
    void update(RegistrationChange change);
}
