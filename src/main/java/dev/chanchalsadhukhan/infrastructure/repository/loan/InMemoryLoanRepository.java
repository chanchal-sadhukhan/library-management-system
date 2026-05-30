package dev.chanchalsadhukhan.infrastructure.repository.loan;

import dev.chanchalsadhukhan.domain.lending.Loan;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryLoanRepository
        implements LoanRepository {

    private final ConcurrentHashMap<UUID, Loan> loans =
            new ConcurrentHashMap<>();

    @Override
    public void save(Loan loan) {
        loans.put(
                loan.getLoanId(),
                loan
        );
    }

    @Override
    public Optional<Loan> findById(UUID id) {
        return Optional.ofNullable(
                loans.get(id)
        );
    }

    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(
                loans.values()
        );
    }

    @Override
    public List<Loan> findByPatronId(UUID patronId) {

        return loans.values()
                .stream()
                .filter(loan ->
                        loan.getPatron()
                                .getPatronId()
                                .equals(patronId))
                .toList();
    }

    @Override
    public Optional<Loan> findActiveLoanByBookIsbn(String isbn) {

        return loans.values()
                .stream()
                .filter(loan ->
                        loan.getBook()
                                .getIsbn()
                                .equals(isbn))
                .filter(loan ->
                        !loan.isReturned())
                .findFirst();
    }

    @Override
    public void delete(UUID id) {
        loans.remove(id);
    }
}
