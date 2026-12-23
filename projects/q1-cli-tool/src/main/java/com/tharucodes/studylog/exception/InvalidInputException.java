package com.tharucodes.studylog.exception;

/**
 * Thrown when CLI arguments, domain fields, or entity lookups fail validation.
 */
public class InvalidInputException extends RuntimeException {

    public InvalidInputException(String message) {
        super(message);
    }
}
