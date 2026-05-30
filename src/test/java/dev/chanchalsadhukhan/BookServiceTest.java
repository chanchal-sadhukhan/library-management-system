package dev.chanchalsadhukhan;

import dev.chanchalsadhukhan.application.service.BookService;
import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.infrastructure.repository.book.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository repository;

    @InjectMocks
    private BookService service;

    @Test
    void shouldAddBook() {

        Book book =
                new Book(
                        "123",
                        "Clean Code",
                        "Robert Martin",
                        2008
                );

        service.addBook(book);

        verify(repository)
                .save(book);
    }
}
