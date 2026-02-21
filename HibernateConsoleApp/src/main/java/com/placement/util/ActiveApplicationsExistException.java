package com.placement.util;

/**
 * Thrown when attempting an operation that is not allowed
 * because active applications already exist.
 */
public class ActiveApplicationsExistException extends Exception {

    private static final long serialVersionUID = 1L;

    public ActiveApplicationsExistException(String message) {
        super(message);
    }

    public ActiveApplicationsExistException(String message, Throwable cause) {
        super(message, cause);
    }
}
