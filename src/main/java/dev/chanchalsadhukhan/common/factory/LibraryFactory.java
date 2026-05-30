package dev.chanchalsadhukhan.common.factory;

import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.branch.Branch;
import dev.chanchalsadhukhan.domain.patron.Patron;

import java.util.UUID;

public final class LibraryFactory {

    private LibraryFactory() {
    }

    public static Book createBook(
            String isbn,
            String title,
            String author,
            int year
    ) {

        return new Book(
                isbn,
                title,
                author,
                year
        );
    }

    public static Patron createPatron(
            String name,
            String email
    ) {

        return new Patron(
                UUID.randomUUID(),
                name,
                email
        );
    }

    public static Branch createBranch(
            String name,
            String address
    ) {

        return new Branch(
                UUID.randomUUID(),
                name,
                address
        );
    }
}
