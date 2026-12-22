package com.RR.DisSpeak.exception;

/** Lanciata quando username o email sono già usati da un altro utente. */
public class UserAlreadyExistsException extends RuntimeException {

    private final String field;

    public UserAlreadyExistsException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
