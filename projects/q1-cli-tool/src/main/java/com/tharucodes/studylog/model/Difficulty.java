package com.tharucodes.studylog.model;

import com.tharucodes.studylog.exception.InvalidInputException;

/**
 * Difficulty level of a DSA problem.
 */
public enum Difficulty {
    EASY("Easy"),
    MEDIUM("Medium"),
    HARD("Hard");

    private final String label;

    Difficulty(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    /**
     * Parses a user-supplied difficulty string (e.g., "easy", "E", "Medium").
     */
    public static Difficulty parse(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new InvalidInputException("Difficulty must not be blank (use Easy, Medium, or Hard).");
        }
        return switch (raw.trim().toUpperCase()) {
            case "E", "EASY" -> EASY;
            case "M", "MEDIUM" -> MEDIUM;
            case "H", "HARD" -> HARD;
            default -> throw new InvalidInputException(
                    "Invalid difficulty '" + raw + "'. Expected Easy, Medium, or Hard.");
        };
    }
}
