package dev.chanchalsadhukhan.application.strategy.recommendation;

import dev.chanchalsadhukhan.application.strategy.RecommendationStrategy;
import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.patron.Patron;

import java.util.List;

public class PopularBookRecommendationStrategy
        implements RecommendationStrategy {

    @Override
    public List<Book> recommend(
            Patron patron,
            List<Book> books
    ) {

        return books.stream()
                .limit(5)
                .toList();
    }
}
