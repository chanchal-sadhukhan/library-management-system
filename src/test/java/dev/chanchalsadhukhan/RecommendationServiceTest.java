package dev.chanchalsadhukhan;

import dev.chanchalsadhukhan.application.service.RecommendationService;
import dev.chanchalsadhukhan.application.strategy.recommendation.PopularBookRecommendationStrategy;
import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.patron.Patron;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;

class RecommendationServiceTest {

    @Test
    void shouldRecommendBooks() {

        RecommendationService service = new RecommendationService();

        List<Book> books =
                List.of(
                        new Book(
                                "1",
                                "Book1",
                                "A",
                                2020
                        ),
                        new Book(
                                "2",
                                "Book2",
                                "B",
                                2021
                        )
                );

        Patron patron =
                new Patron(
                        UUID.randomUUID(),
                        "John",
                        "john@test.com"
                );

        List<Book> recommendations =
                service.recommend(
                        new PopularBookRecommendationStrategy(),
                        patron,
                        books
                );

        assertFalse(
                recommendations.isEmpty()
        );
    }
}
