package model;

/**
 * Domain model representing a campus event participant.
 */
public class Participant {

    private String participantId;
    private String name;
    private String email;
    private ParticipantType type;

    public Participant(String participantId,
                       String name,
                       String email,
                       ParticipantType type) {
        this.participantId = participantId;
        this.name = name;
        this.email = email;
        this.type = type;
    }

    public String getParticipantId() {
        return participantId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public ParticipantType getType() {
        return type;
    }

    @Override
    public String toString() {
        return participantId + " | " + name + " | " + email + " | " + type;
    }
}
