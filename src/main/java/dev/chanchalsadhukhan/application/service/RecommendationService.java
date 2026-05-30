package dev.chanchalsadhukhan.application.service;

import dev.chanchalsadhukhan.application.strategy.RecommendationStrategy;
import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.patron.Patron;

import java.util.List;

public class RecommendationService {

    public List<Book> recommend(
            RecommendationStrategy strategy,
            Patron patron,
            List<Book> books
    ) {

        return strategy.recommend(
                patron,
                books
        );
    }
}
