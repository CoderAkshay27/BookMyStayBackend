package com.akshay.bookmystay.exception;

public class InvalidBookingException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidBookingException(String message) {
        super(message);
    }

    public InvalidBookingException(String message, Throwable cause) {
        super(message, cause);
    }
}

