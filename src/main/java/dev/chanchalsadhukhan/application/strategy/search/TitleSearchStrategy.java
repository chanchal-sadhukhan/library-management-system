package dev.chanchalsadhukhan.application.strategy.search;

import dev.chanchalsadhukhan.application.strategy.SearchStrategy;
import dev.chanchalsadhukhan.domain.book.Book;

import java.util.List;

public class TitleSearchStrategy
        implements SearchStrategy {

    @Override
    public List<Book> search(
            List<Book> books,
            String keyword
    ) {

        return books.stream()
                .filter(book ->
                        book.getTitle()
                                .toLowerCase()
                                .contains(
                                        keyword.toLowerCase()
                                ))
                .toList();
    }
}
