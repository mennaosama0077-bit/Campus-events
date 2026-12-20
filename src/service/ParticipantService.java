package service;

import model.Participant;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Service responsible for storing, validating, and retrieving participants.
 */
public class ParticipantService {

    private Map<String, Participant> participants = new LinkedHashMap<>();

    public ParticipantService() {
    }

    /**
     * Adds a new participant after validating required fields and ID uniqueness.
     */
    public String addParticipant(Participant participant) {
        if (participant == null) {
            return "Participant cannot be null.";
        }

        String participantId = participant.getParticipantId();
        if (participantId == null || participantId.trim().isEmpty()) {
            return "Participant ID cannot be empty.";
        }

        String name = participant.getName();
        if (name == null || name.trim().isEmpty()) {
            return "Participant name cannot be empty.";
        }

        if (participant.getType() == null) {
            return "Participant type must be STUDENT or STAFF.";
        }

        // Prevent duplicate participant IDs
        if (participants.containsKey(participantId)) {
            return "Participant with ID " + participantId + " already exists.";
        }

        participants.put(participantId, participant);
        return "Participant added successfully: " + participantId;
    }

    /**
     * Finds a participant by ID, or returns null if not found.
     */
    public Participant findParticipant(String participantId) {
        if (participantId == null) {
            return null;
        }
        return participants.get(participantId);
    }

    /**
     * Returns a defensive copy of all registered participants.
     */
    public List<Participant> getAllParticipants() {
        return new ArrayList<>(participants.values());
    }
}
