package dev.chanchalsadhukhan.infrastructure.repository.reservation;

import dev.chanchalsadhukhan.domain.reservation.Reservation;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryReservationRepository
        implements ReservationRepository {

    private final ConcurrentHashMap<UUID, Reservation>
            reservations =
            new ConcurrentHashMap<>();

    @Override
    public void save(
            Reservation reservation
    ) {
        reservations.put(
                reservation.getReservationId(),
                reservation
        );
    }

    @Override
    public Optional<Reservation> findById(
            UUID id
    ) {
        return Optional.ofNullable(
                reservations.get(id)
        );
    }

    @Override
    public List<Reservation> findAll() {
        return new ArrayList<>(
                reservations.values()
        );
    }

    @Override
    public void delete(UUID id) {
        reservations.remove(id);
    }
}
