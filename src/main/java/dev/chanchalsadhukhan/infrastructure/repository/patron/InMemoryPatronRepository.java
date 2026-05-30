package dev.chanchalsadhukhan.infrastructure.repository.patron;

import dev.chanchalsadhukhan.domain.patron.Patron;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryPatronRepository
        implements PatronRepository {

    private final ConcurrentHashMap<UUID, Patron> patrons =
            new ConcurrentHashMap<>();

    @Override
    public void save(Patron patron) {
        patrons.put(
                patron.getPatronId(),
                patron
        );
    }

    @Override
    public Optional<Patron> findById(UUID id) {
        return Optional.ofNullable(
                patrons.get(id)
        );
    }

    @Override
    public List<Patron> findAll() {
        return new ArrayList<>(
                patrons.values()
        );
    }

    @Override
    public void delete(UUID id) {
        patrons.remove(id);
    }
}
