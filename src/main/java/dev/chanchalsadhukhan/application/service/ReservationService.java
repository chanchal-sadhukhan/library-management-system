package dev.chanchalsadhukhan.application.service;

import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.patron.Patron;
import dev.chanchalsadhukhan.domain.reservation.Reservation;
import dev.chanchalsadhukhan.infrastructure.repository.reservation.ReservationRepository;

import java.util.UUID;

public class ReservationService {

    private final ReservationRepository repository;

    public ReservationService(
            ReservationRepository repository
    ) {
        this.repository = repository;
    }

    public Reservation reserveBook(
            Book book,
            Patron patron
    ) {

        Reservation reservation =
                new Reservation(
                        UUID.randomUUID(),
                        book,
                        patron
                );

        repository.save(reservation);

        return reservation;
    }
}
