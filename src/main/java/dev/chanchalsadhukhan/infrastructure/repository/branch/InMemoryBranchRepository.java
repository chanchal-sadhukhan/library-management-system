package dev.chanchalsadhukhan.infrastructure.repository.branch;

import dev.chanchalsadhukhan.domain.branch.Branch;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryBranchRepository
        implements BranchRepository {

    private final ConcurrentHashMap<UUID, Branch>
            branches =
            new ConcurrentHashMap<>();

    @Override
    public void save(
            Branch branch
    ) {
        branches.put(
                branch.getBranchId(),
                branch
        );
    }

    @Override
    public Optional<Branch> findById(
            UUID id
    ) {
        return Optional.ofNullable(
                branches.get(id)
        );
    }

    @Override
    public List<Branch> findAll() {
        return new ArrayList<>(
                branches.values()
        );
    }

    @Override
    public void delete(UUID id) {
        branches.remove(id);
    }
}
