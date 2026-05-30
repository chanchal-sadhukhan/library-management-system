package dev.chanchalsadhukhan.application.service;

import dev.chanchalsadhukhan.application.strategy.SearchStrategy;
import dev.chanchalsadhukhan.common.exception.BookNotFoundException;
import dev.chanchalsadhukhan.common.exception.DuplicateBookException;
import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.infrastructure.repository.book.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class BookService {

    private static final Logger log =
            LoggerFactory.getLogger(
                    BookService.class
            );

    private final BookRepository repository;

    public BookService(
            BookRepository repository
    ) {
        this.repository = repository;
    }

    public void addBook(Book book) {

        if (repository.existsByIsbn(
                book.getIsbn()
        )) {

            throw new DuplicateBookException(
                    book.getIsbn()
            );
        }

        repository.save(book);

        log.info(
                "Book added: {}",
                book.getTitle()
        );
    }

    public void removeBook(
            String isbn
    ) {

        if (!repository.existsByIsbn(
                isbn
        )) {

            throw new BookNotFoundException(
                    isbn
            );
        }

        repository.delete(isbn);

        log.info(
                "Book removed: {}",
                isbn
        );
    }

    public Book getBook(
            String isbn
    ) {

        return repository.findByIsbn(
                        isbn
                )
                .orElseThrow(
                        () ->
                                new BookNotFoundException(
                                        isbn
                                )
                );
    }

    public List<Book> search(
            SearchStrategy strategy,
            String keyword
    ) {

        return strategy.search(
                repository.findAll(),
                keyword
        );
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }
}
