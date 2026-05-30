package dev.chanchalsadhukhan.domain.book;

import java.util.Objects;

public class Book {

    private final String isbn;
    private String title;
    private String author;
    private int publicationYear;
    private BookStatus status;

    public Book(
            String isbn,
            String title,
            String author,
            int publicationYear
    ) {

        validateIsbn(isbn);
        validateTitle(title);
        validateAuthor(author);

        this.isbn = isbn;
        this.title = title.trim();
        this.author = author.trim();
        this.publicationYear = publicationYear;
        this.status = BookStatus.AVAILABLE;
    }

    private void validateIsbn(String isbn) {

        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN cannot be null or blank");
        }
    }

    private void validateTitle(String title) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }
    }

    private void validateAuthor(String author) {

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be null or blank");
        }
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        validateTitle(title);
        this.title = title.trim();
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        validateAuthor(author);
        this.author = author.trim();
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public BookStatus getStatus() {
        return status;
    }

    public boolean isAvailable() {
        return status == BookStatus.AVAILABLE;
    }

    public void markBorrowed() {
        this.status = BookStatus.BORROWED;
    }

    public void markAvailable() {
        this.status = BookStatus.AVAILABLE;
    }

    public void markReserved() {
        this.status = BookStatus.RESERVED;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Book book)) {
            return false;
        }

        return Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {

        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publicationYear=" + publicationYear +
                ", status=" + status +
                '}';
    }
}
