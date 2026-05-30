package dev.chanchalsadhukhan.infrastructure.repository.branch;

import dev.chanchalsadhukhan.domain.branch.Branch;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BranchRepository {

    void save(Branch branch);

    Optional<Branch> findById(UUID id);

    List<Branch> findAll();

    void delete(UUID id);
}
