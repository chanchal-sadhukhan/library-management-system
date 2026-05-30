package dev.chanchalsadhukhan.infrastructure.notification;

import dev.chanchalsadhukhan.domain.book.Book;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmailNotificationObserver
        implements ReservationObserver {

    private static final Logger log =
            LoggerFactory.getLogger(
                    EmailNotificationObserver.class
            );

    private final String email;

    public EmailNotificationObserver(
            String email
    ) {
        this.email = email;
    }

    @Override
    public void notify(Book book) {

        log.info(
                "Email sent to {} for book {}",
                email,
                book.getTitle()
        );
    }
}
