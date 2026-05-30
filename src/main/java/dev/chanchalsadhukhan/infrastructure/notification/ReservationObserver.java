package dev.chanchalsadhukhan.infrastructure.notification;

import dev.chanchalsadhukhan.domain.book.Book;

public interface ReservationObserver {
    void notify(Book book);
}
