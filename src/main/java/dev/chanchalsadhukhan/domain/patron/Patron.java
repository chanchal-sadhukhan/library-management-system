package dev.chanchalsadhukhan.domain.patron;

import dev.chanchalsadhukhan.domain.lending.Loan;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Patron {

    private final UUID patronId;

    private String name;

    private String email;

    private final List<Loan> borrowingHistory;

    public Patron(
            UUID patronId,
            String name,
            String email
    ) {

        validateName(name);
        validateEmail(email);

        this.patronId = Objects.requireNonNull(patronId, "Patron id cannot be null");

        this.name = name.trim();
        this.email = email.trim();

        this.borrowingHistory = new ArrayList<>();
    }

    private void validateName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
    }

    private void validateEmail(String email) {

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be blank");
        }
    }

    public UUID getPatronId() {
        return patronId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        validateName(name);

        this.name = name.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        validateEmail(email);

        this.email = email.trim();
    }

    public List<Loan> getBorrowingHistory() {

        return List.copyOf(
                borrowingHistory
        );
    }

    public void addLoan(Loan loan
    ) {
        borrowingHistory.add(loan);
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        if (!(o instanceof Patron patron)) {
            return false;
        }

        return patronId.equals(patron.patronId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                patronId
        );
    }

    @Override
    public String toString() {

        return "Patron{" +
                "patronId=" + patronId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
