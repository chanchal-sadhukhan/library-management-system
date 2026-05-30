package dev.chanchalsadhukhan.infrastructure.repository.patron;

import dev.chanchalsadhukhan.domain.patron.Patron;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PatronRepository {

    void save(Patron patron);

    Optional<Patron> findById(UUID id);

    List<Patron> findAll();

    void delete(UUID id);
}
