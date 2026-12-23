package com.tharucodes.studylog.model;

import com.tharucodes.studylog.exception.InvalidInputException;

/**
 * Four-stage mastery status matching the Zero to Offer progress model.
 */
public enum ProblemStatus {
    ATTEMPTED("Attempted", false),
    SOLVED_INDEPENDENTLY("Solved independently", true),
    RE_SOLVED("Re-solved after one week", true),
    INTERVIEW_READY("Interview-ready", true);

    private final String label;
    private final boolean countsAsSolved;

    ProblemStatus(String label, boolean countsAsSolved) {
        this.label = label;
        this.countsAsSolved = countsAsSolved;
    }

    public String label() {
        return label;
    }

    public boolean countsAsSolved() {
        return countsAsSolved;
    }

    /**
     * Parses either canonical labels or compact CLI aliases (attempted, solved, resolved, ready).
     */
    public static ProblemStatus parse(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new InvalidInputException(
                    "Status must not be blank (use attempted, solved, resolved, or ready).");
        }
        String normalized = raw.trim().toLowerCase().replace('_', '-').replaceAll("\\s+", " ");
        return switch (normalized) {
            case "attempted" -> ATTEMPTED;
            case "solved", "solved independently", "solved-independently" -> SOLVED_INDEPENDENTLY;
            case "resolved", "re-solved", "re-solved after one week", "resolved after one week" -> RE_SOLVED;
            case "ready", "interview-ready", "interview ready" -> INTERVIEW_READY;
            default -> throw new InvalidInputException(
                    "Invalid status '" + raw + "'. Expected attempted, solved, resolved, or ready.");
        };
    }
}
