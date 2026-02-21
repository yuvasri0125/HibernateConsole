package com.placement.util;

/**
 * Thrown when a student does not meet eligibility criteria
 * for applying to a company.
 */
public class EligibilityViolationException extends Exception {

    private static final long serialVersionUID = 1L;

    public EligibilityViolationException(String message) {
        super(message);
    }

    public EligibilityViolationException(String message, Throwable cause) {
        super(message, cause);
    }
}
