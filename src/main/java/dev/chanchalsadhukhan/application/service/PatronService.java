package dev.chanchalsadhukhan.application.service;

import dev.chanchalsadhukhan.common.exception.PatronNotFoundException;
import dev.chanchalsadhukhan.domain.patron.Patron;
import dev.chanchalsadhukhan.infrastructure.repository.patron.PatronRepository;

import java.util.List;
import java.util.UUID;

public class PatronService {

    private final PatronRepository repository;

    public PatronService(PatronRepository repository) {
        this.repository = repository;
    }

    public void registerPatron(Patron patron) {

        repository.save(patron);
    }

    public Patron getPatron(UUID patronId) {

        return repository.findById(patronId)
                .orElseThrow(
                        () ->
                                new PatronNotFoundException(
                                        patronId.toString()
                                )
                );
    }

    public List<Patron> getAllPatrons() {
        return repository.findAll();
    }
}
