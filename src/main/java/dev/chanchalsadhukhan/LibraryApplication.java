package dev.chanchalsadhukhan;

import dev.chanchalsadhukhan.application.service.BookService;
import dev.chanchalsadhukhan.application.service.LendingService;
import dev.chanchalsadhukhan.common.factory.LibraryFactory;
import dev.chanchalsadhukhan.domain.book.Book;
import dev.chanchalsadhukhan.domain.patron.Patron;
import dev.chanchalsadhukhan.infrastructure.repository.book.InMemoryBookRepository;
import dev.chanchalsadhukhan.infrastructure.repository.loan.InMemoryLoanRepository;

public class LibraryApplication {

    public static void main(String[] args) {

        InMemoryBookRepository bookRepository = new InMemoryBookRepository();

        InMemoryLoanRepository loanRepository = new InMemoryLoanRepository();

        BookService bookService = new BookService(bookRepository);

        LendingService lendingService = new LendingService(bookRepository, loanRepository);

        Book cleanCode = LibraryFactory.createBook(
                        "9780132350884",
                        "Clean Code",
                        "Robert Martin",
                        2008
                );

        bookService.addBook(cleanCode);

        Patron patron = LibraryFactory.createPatron(
                        "Chanchal",
                        "test@test.com"
                );

        lendingService.checkoutBook(
                cleanCode.getIsbn(),
                patron
        );

        System.out.println("Library demo executed successfully.");
    }
}
