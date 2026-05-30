package dev.chanchalsadhukhan;

import dev.chanchalsadhukhan.application.service.PatronService;
import dev.chanchalsadhukhan.domain.patron.Patron;
import dev.chanchalsadhukhan.infrastructure.repository.patron.PatronRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.UUID;

class PatronServiceTest {

    @Test
    void shouldRegisterPatron() {

        PatronRepository repository =
                Mockito.mock(
                        PatronRepository.class
                );

        PatronService service =
                new PatronService(
                        repository
                );

        Patron patron =
                new Patron(
                        UUID.randomUUID(),
                        "John",
                        "john@test.com"
                );

        service.registerPatron(
                patron
        );

        Mockito.verify(repository)
                .save(patron);
    }
}