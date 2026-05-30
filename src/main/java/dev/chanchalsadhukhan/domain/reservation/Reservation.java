package dev.chanchalsadhukhan.domain.reservation;

import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.patron.Patron;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Reservation {

    private final UUID reservationId;

    private final Book book;

    private final Patron patron;

    private final LocalDateTime reservedAt;

    private ReservationStatus status;

    public Reservation(
            UUID reservationId,
            Book book,
            Patron patron
    ) {

        this.reservationId =
                Objects.requireNonNull(
                        reservationId
                );

        this.book =
                Objects.requireNonNull(book);

        this.patron =
                Objects.requireNonNull(patron);

        this.reservedAt =
                LocalDateTime.now();

        this.status =
                ReservationStatus.ACTIVE;
    }

    public UUID getReservationId() {
        return reservationId;
    }

    public Book getBook() {
        return book;
    }

    public Patron getPatron() {
        return patron;
    }

    public LocalDateTime getReservedAt() {
        return reservedAt;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void fulfill() {
        status =
                ReservationStatus.FULFILLED;
    }

    public void cancel() {
        status =
                ReservationStatus.CANCELLED;
    }
}
