package dev.chanchalsadhukhan.domain.branch;

import dev.chanchalsadhukhan.domain.book.Book;

import java.util.*;

public class Branch {

    private final UUID branchId;

    private String name;

    private String address;

    private final Set<Book> inventory;

    public Branch(
            UUID branchId,
            String name,
            String address
    ) {

        this.branchId =
                Objects.requireNonNull(
                        branchId
                );

        this.name =
                Objects.requireNonNull(
                        name
                );

        this.address =
                Objects.requireNonNull(
                        address
                );

        this.inventory =
                new HashSet<>();
    }

    public UUID getBranchId() {
        return branchId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public Set<Book> getInventory() {
        return Collections.unmodifiableSet(
                inventory
        );
    }

    public void addBook(Book book) {
        inventory.add(book);
    }

    public void removeBook(Book book) {
        inventory.remove(book);
    }

    public boolean containsBook(Book book) {
        return inventory.contains(book);
    }
}
