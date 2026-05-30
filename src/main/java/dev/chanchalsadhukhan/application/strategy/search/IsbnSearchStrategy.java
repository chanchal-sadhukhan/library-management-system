package dev.chanchalsadhukhan.application.strategy.search;

import dev.chanchalsadhukhan.application.strategy.SearchStrategy;
import dev.chanchalsadhukhan.domain.book.Book;

import java.util.List;

public class IsbnSearchStrategy
        implements SearchStrategy {

    @Override
    public List<Book> search(
            List<Book> books,
            String keyword
    ) {

        return books.stream()
                .filter(book ->
                        book.getIsbn()
                                .equalsIgnoreCase(
                                        keyword
                                ))
                .toList();
    }
}
