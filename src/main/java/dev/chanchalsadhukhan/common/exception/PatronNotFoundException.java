package dev.chanchalsadhukhan.common.exception;

public class PatronNotFoundException extends LibraryException {
    public PatronNotFoundException(String id) {
        super("Patron not found. Id: " + id);
    }
}
