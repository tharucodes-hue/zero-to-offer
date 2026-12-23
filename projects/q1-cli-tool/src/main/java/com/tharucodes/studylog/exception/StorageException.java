package com.tharucodes.studylog.exception;

/**
 * Thrown when reading or writing problem records to disk fails.
 */
public class StorageException extends RuntimeException {

    public StorageException(String message, Throwable cause) {
        super(message, cause);
    }

    public StorageException(String message) {
        super(message);
    }
}
