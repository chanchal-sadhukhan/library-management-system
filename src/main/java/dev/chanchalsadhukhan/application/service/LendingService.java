package dev.chanchalsadhukhan.application.service;

import dev.chanchalsadhukhan.common.exception.BookUnavailableException;
import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.lending.Loan;
import dev.chanchalsadhukhan.domain.patron.Patron;
import dev.chanchalsadhukhan.infrastructure.repository.book.BookRepository;
import dev.chanchalsadhukhan.infrastructure.repository.loan.LoanRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class LendingService {

    private static final Logger log =
            LoggerFactory.getLogger(
                    LendingService.class
            );

    private final BookRepository bookRepository;

    private final LoanRepository loanRepository;

    public LendingService(
            BookRepository bookRepository,
            LoanRepository loanRepository
    ) {

        this.bookRepository = bookRepository;
        this.loanRepository = loanRepository;
    }

    public Loan checkoutBook(
            String isbn,
            Patron patron
    ) {

        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow();

        if (!book.isAvailable()) {

            throw new BookUnavailableException(
                    isbn
            );
        }

        book.markBorrowed();

        Loan loan =
                new Loan(
                        UUID.randomUUID(),
                        book,
                        patron
                );

        patron.addLoan(loan);

        loanRepository.save(loan);

        log.info("{} borrowed {}", patron.getName(), book.getTitle());

        return loan;
    }

    public void returnBook(String isbn) {

        Loan loan =
                loanRepository
                        .findActiveLoanByBookIsbn(
                                isbn
                        )
                        .orElseThrow();

        loan.markReturned();

        loan.getBook()
                .markAvailable();

        log.info("Book returned {}", isbn);
    }
}
