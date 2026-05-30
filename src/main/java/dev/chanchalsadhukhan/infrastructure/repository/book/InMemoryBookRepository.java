package dev.chanchalsadhukhan.infrastructure.repository.book;

import dev.chanchalsadhukhan.domain.book.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryBookRepository
        implements BookRepository {

    private final ConcurrentHashMap<String, Book> books =
            new ConcurrentHashMap<>();

    @Override
    public void save(Book book) {
        books.put(book.getIsbn(), book);
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(
                books.get(isbn)
        );
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(
                books.values()
        );
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        return books.containsKey(isbn);
    }

    @Override
    public void delete(String isbn) {
        books.remove(isbn);
    }
}