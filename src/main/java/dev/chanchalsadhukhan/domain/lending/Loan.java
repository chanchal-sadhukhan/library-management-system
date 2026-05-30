package dev.chanchalsadhukhan.domain.lending;

import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.patron.Patron;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Loan {

    private final UUID loanId;

    private final Book book;

    private final Patron patron;

    private final LocalDate borrowedDate;

    private LocalDate returnedDate;

    public Loan(
            UUID loanId,
            Book book,
            Patron patron
    ) {

        this.loanId = Objects.requireNonNull(loanId);

        this.book = Objects.requireNonNull(book);

        this.patron = Objects.requireNonNull(patron);

        this.borrowedDate = LocalDate.now();
    }

    public UUID getLoanId() {
        return loanId;
    }

    public Book getBook() {
        return book;
    }

    public Patron getPatron() {
        return patron;
    }

    public LocalDate getBorrowedDate() {
        return borrowedDate;
    }

    public LocalDate getReturnedDate() {
        return returnedDate;
    }

    public boolean isReturned() {
        return returnedDate != null;
    }

    public void markReturned() {

        if (returnedDate == null) {
            returnedDate = LocalDate.now();
        }
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Loan loan)) {
            return false;
        }

        return loanId.equals(
                loan.loanId
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                loanId
        );
    }
}
