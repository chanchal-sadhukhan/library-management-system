package dev.chanchalsadhukhan.application.strategy;

import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.patron.Patron;
import java.util.List;

public interface RecommendationStrategy {
    List<Book> recommend(
            Patron patron,
            List<Book> books
    );
}
