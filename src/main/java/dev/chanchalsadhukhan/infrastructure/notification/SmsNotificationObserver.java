package dev.chanchalsadhukhan.infrastructure.notification;

import dev.chanchalsadhukhan.domain.book.Book;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SmsNotificationObserver
        implements ReservationObserver {

    private static final Logger log =
            LoggerFactory.getLogger(
                    SmsNotificationObserver.class
            );

    private final String phoneNumber;

    public SmsNotificationObserver(
            String phoneNumber
    ) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void notify(Book book) {

        log.info(
                "SMS sent to {} for {}",
                phoneNumber,
                book.getTitle()
        );
    }
}
