package dev.chanchalsadhukhan;

import dev.chanchalsadhukhan.application.service.LendingService;
import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.book.BookStatus;
import dev.chanchalsadhukhan.domain.patron.Patron;
import dev.chanchalsadhukhan.infrastructure.repository.book.BookRepository;
import dev.chanchalsadhukhan.infrastructure.repository.loan.LoanRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class LendingServiceTest {

    @Test
    void shouldCheckoutBook() {

        BookRepository bookRepository =
                mock(BookRepository.class);

        LoanRepository loanRepository =
                mock(LoanRepository.class);

        Book book =
                new Book(
                        "111",
                        "DDD",
                        "Evans",
                        2004
                );

        Patron patron =
                new Patron(
                        UUID.randomUUID(),
                        "John",
                        "john@test.com"
                );

        when(
                bookRepository.findByIsbn(
                        "111"
                )
        ).thenReturn(
                Optional.of(book)
        );

        LendingService service =
                new LendingService(
                        bookRepository,
                        loanRepository
                );

        service.checkoutBook(
                "111",
                patron
        );

        assertEquals(
                BookStatus.BORROWED,
                book.getStatus()
        );
    }
}