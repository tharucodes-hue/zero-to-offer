package com.tharucodes.studylog.validation;

import com.tharucodes.studylog.exception.InvalidInputException;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Input validation helpers for CLI arguments and domain fields.
 */
public final class InputValidator {

    private InputValidator() {
    }

    public static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new InvalidInputException(fieldName + " must not be blank.");
        }
        String trimmed = value.trim();
        if (trimmed.length() > 120) {
            throw new InvalidInputException(fieldName + " must be 120 characters or fewer.");
        }
        return trimmed;
    }

    public static String sanitizeNotes(String value) {
        if (value == null || value.isBlank()) {
            return "";
        }
        String trimmed = value.trim().replace("\r", " ").replace("\n", " ");
        if (trimmed.length() > 240) {
            throw new InvalidInputException("Notes must be 240 characters or fewer.");
        }
        return trimmed;
    }

    public static int parsePositiveId(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new InvalidInputException("Problem ID must not be blank.");
        }
        try {
            int id = Integer.parseInt(raw.trim());
            if (id <= 0) {
                throw new InvalidInputException("Problem ID must be a positive integer.");
            }
            return id;
        } catch (NumberFormatException ex) {
            throw new InvalidInputException("Invalid problem ID '" + raw + "'. Expected a positive integer.");
        }
    }

    public static LocalDate parseDateOrDefault(String raw, LocalDate fallback) {
        if (raw == null || raw.isBlank()) {
            return fallback;
        }
        try {
            return LocalDate.parse(raw.trim());
        } catch (DateTimeParseException ex) {
            throw new InvalidInputException("Invalid date '" + raw + "'. Expected YYYY-MM-DD format.");
        }
    }
}
