package dev.chanchalsadhukhan.application.strategy.recommendation;

import dev.chanchalsadhukhan.application.strategy.RecommendationStrategy;
import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.patron.Patron;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AuthorRecommendationStrategy
        implements RecommendationStrategy {

    @Override
    public List<Book> recommend(
            Patron patron,
            List<Book> books
    ) {

        Set<String> authors =
                patron.getBorrowingHistory()
                        .stream()
                        .map(loan ->
                                loan.getBook()
                                        .getAuthor())
                        .collect(Collectors.toSet());

        return books.stream()
                .filter(book ->
                        authors.contains(
                                book.getAuthor()
                        ))
                .toList();
    }
}
