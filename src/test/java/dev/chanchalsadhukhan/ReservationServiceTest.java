package dev.chanchalsadhukhan;

import dev.chanchalsadhukhan.application.service.ReservationService;
import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.patron.Patron;
import dev.chanchalsadhukhan.infrastructure.repository.reservation.ReservationRepository;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.mockito.Mockito.*;

class ReservationServiceTest {

    @Test
    void shouldReserveBook() {

        ReservationRepository repository =
                mock(ReservationRepository.class);

        ReservationService service =
                new ReservationService(repository);

        Book book =
                new Book(
                        "1",
                        "Java",
                        "Oracle",
                        2024
                );

        Patron patron =
                new Patron(
                        UUID.randomUUID(),
                        "John",
                        "john@test.com"
                );

        service.reserveBook(
                book,
                patron
        );

        verify(repository)
                .save(any());
    }
}
