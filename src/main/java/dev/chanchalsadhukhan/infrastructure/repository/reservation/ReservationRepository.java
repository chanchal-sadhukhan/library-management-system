package dev.chanchalsadhukhan.infrastructure.repository.reservation;

import dev.chanchalsadhukhan.domain.reservation.Reservation;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReservationRepository {

    void save(Reservation reservation);

    Optional<Reservation> findById(UUID id);

    List<Reservation> findAll();

    void delete(UUID id);
}
