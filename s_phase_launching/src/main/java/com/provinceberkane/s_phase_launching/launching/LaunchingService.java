package com.provinceberkane.s_phase_launching.launching;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
public interface LaunchingService {
    CompletableFuture<Launching> saveAsync(Launching launching);
    CompletableFuture<List<Launching>> getAllAsync() throws InterruptedException;
    CompletableFuture<Optional<Launching>> getLaunchingByComponentIdAsync(String componentId);

    CompletableFuture<Optional<Launching>> findByIdAsync(Long launchingId);
    CompletableFuture<Boolean> existsByComponentId(String componentId);
    List<String> getLaunchingsByComponentId(List<String> id);
}
