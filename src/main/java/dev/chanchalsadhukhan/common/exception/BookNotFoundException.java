package dev.chanchalsadhukhan.common.exception;

public class BookNotFoundException extends LibraryException {
    public BookNotFoundException(String isbn) {
        super("Book not found. ISBN: " + isbn);
    }
}
