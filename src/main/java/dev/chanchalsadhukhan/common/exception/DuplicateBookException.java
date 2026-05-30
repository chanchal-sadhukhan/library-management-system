package dev.chanchalsadhukhan.common.exception;

public class DuplicateBookException extends LibraryException {
    public DuplicateBookException(String isbn) {
        super("Book already exists. ISBN: " + isbn);
    }
}
