package dev.chanchalsadhukhan.common.exception;

public class BookUnavailableException extends LibraryException {
    public BookUnavailableException(String isbn) {
        super("Book is not available. ISBN: " + isbn);
    }
}
