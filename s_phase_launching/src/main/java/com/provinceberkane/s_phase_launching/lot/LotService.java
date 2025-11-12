package com.provinceberkane.s_phase_launching.lot;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
public interface LotService {
    CompletableFuture<Lot> saveAsync(Lot lot);

    CompletableFuture<List<Lot>> getAllAsync() throws InterruptedException;

    CompletableFuture<Optional<Lot>> getById(Long id) throws InterruptedException;

    CompletableFuture<List<Lot>> findByLaunchingId(Long launchingId);

    CompletableFuture<Page<Lot>> findByTitledContainingIgnoreCase(String title, Pageable pageable);

    CompletableFuture<List<Lot>> findByEnterpriseId(Long enterpriseId);

    CompletableFuture<Page<Lot>> findByEnterpriseId(Long enterpriseId, Pageable pageable);

    CompletableFuture<Page<Lot>> findByLaunchingIdIn(List<Long> launchingIds, Pageable pageable);

    Optional<Lot> updateLot(Lot lotNew);

}
