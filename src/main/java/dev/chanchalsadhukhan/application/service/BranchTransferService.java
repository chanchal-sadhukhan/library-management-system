package dev.chanchalsadhukhan.application.service;

import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.branch.Branch;

public class BranchTransferService {

    public void transferBook(
            Book book,
            Branch source,
            Branch destination
    ) {

        source.removeBook(book);

        destination.addBook(book);
    }
}
