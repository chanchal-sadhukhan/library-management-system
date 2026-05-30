package dev.chanchalsadhukhan.infrastructure.notification;

import dev.chanchalsadhukhan.domain.book.Book;

import java.util.ArrayList;
import java.util.List;

public class ReservationNotifier {

    private final List<ReservationObserver>
            observers =
            new ArrayList<>();

    public void subscribe(
            ReservationObserver observer
    ) {
        observers.add(observer);
    }

    public void unsubscribe(
            ReservationObserver observer
    ) {
        observers.remove(observer);
    }

    public void notifyObservers(
            Book book
    ) {

        observers.forEach(
                observer ->
                        observer.notify(book)
        );
    }
}
