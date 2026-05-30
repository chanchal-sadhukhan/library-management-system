package dev.chanchalsadhukhan.infrastructure.repository.loan;

import dev.chanchalsadhukhan.domain.lending.Loan;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoanRepository {

    void save(Loan loan);

    Optional<Loan> findById(UUID id);

    List<Loan> findAll();

    List<Loan> findByPatronId(UUID patronId);

    Optional<Loan> findActiveLoanByBookIsbn(String isbn);

    void delete(UUID id);
}
