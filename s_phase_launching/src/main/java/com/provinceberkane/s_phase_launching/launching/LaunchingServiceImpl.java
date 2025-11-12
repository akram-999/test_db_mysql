// package com.provinceberkane.s_phase_launching.launching;

// import lombok.AllArgsConstructor;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.stereotype.Service;

// import java.util.*;
// import java.util.concurrent.CompletableFuture;
// import java.util.stream.Collectors;

// @Service
// @AllArgsConstructor
// @Slf4j
// public class LaunchingServiceImpl implements LaunchingService {

//     private final LaunchingRepository launchingRepository;
//     @Override
//     public CompletableFuture<Launching> saveAsync(Launching launching) {
//         Optional<Launching> launching1= launchingRepository.findByComponentId(launching.getComponentId());
//         System.out.println(launchingRepository.findByComponentId(launching.getComponentId()));
//         if(launching1.isPresent()){
//             launching1.get().setTypeMarche(launching.getTypeMarche());
//             launching1.get().setProcurementMode(launching.getProcurementMode());
//             launching1.get().setInfoPublications(launching.getInfoPublications());
//             launching1.get().setCreatedAt(launching.getCreatedAt());
//             launching1.get().setDatePublicationPMMP(launching.getDatePublicationPMMP());
//             launching1.get().setCompleted(true);
//             return CompletableFuture.supplyAsync(() -> launchingRepository.save(launching1.get()));
//         }
//         else
//             launching.setCompleted(true);
//             return CompletableFuture.supplyAsync(() -> launchingRepository.save(launching));
//     }
//     @Override
//     public CompletableFuture<List<Launching>> getAllAsync() {
//         final long start = System.currentTimeMillis();
//         log.info("Request to get a list of Launching");
//         List<Launching> launchingList = launchingRepository.findAll();
//         log.info("Elapsed time: {}", (System.currentTimeMillis() - start));
//         return CompletableFuture.supplyAsync(() -> launchingList);
//     }
//     @Override
//     public CompletableFuture<Optional<Launching>> getLaunchingByComponentIdAsync(String componentId) {
//         return CompletableFuture.supplyAsync(() -> launchingRepository.findByComponentId(componentId));
//     }

//     @Override
//     public CompletableFuture<Optional<Launching>> findByIdAsync(String launchingId) {
//         return CompletableFuture.supplyAsync(() -> launchingRepository.findById(launchingId));
//     }

//     @Override
//     public CompletableFuture<Boolean> existsByComponentId(String componentId) {
//         return CompletableFuture.supplyAsync(()-> launchingRepository.existsByComponentId(componentId));
//     }
//     @Override
//     public List<String> getLaunchingsByComponentIds(List<String> ids) {
//         //return launchingRepository.findByComponentIdIn(ids);
//         List<Launching> launchings = launchingRepository.findByComponentIdIn(ids);
//         return launchings.stream().map(Launching::getId).collect(Collectors.toList());
//     }
// }
package com.provinceberkane.s_phase_launching.launching;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Slf4j
public class LaunchingServiceImpl implements LaunchingService {

    private final LaunchingRepository launchingRepository;

    @Override
    public CompletableFuture<Launching> saveAsync(Launching launching) {
        return CompletableFuture.supplyAsync(() -> {
            Optional<Launching> existing = launchingRepository.findByComponentId(launching.getComponentId());
            if (existing.isPresent()) {
                Launching toUpdate = existing.get();
                toUpdate.setTypeMarche(launching.getTypeMarche());
                toUpdate.setProcurementMode(launching.getProcurementMode());
                toUpdate.setInfoPublications(launching.getInfoPublications()); // automatically cascades to InfoPublication
                toUpdate.setDatePublicationPMMP(launching.getDatePublicationPMMP());
                toUpdate.setCompleted(true);
                return launchingRepository.save(toUpdate);
            } else {
                launching.setCompleted(true);
                return launchingRepository.save(launching);
            }
        });
    }

    @Override
    public CompletableFuture<List<Launching>> getAllAsync() {
        return CompletableFuture.supplyAsync(() -> {
            log.info("Request to get all Launchings");
            return launchingRepository.findAll();
        });
    }

    @Override
    public CompletableFuture<Optional<Launching>> getLaunchingByComponentIdAsync(String componentId) {
        return CompletableFuture.supplyAsync(() -> launchingRepository.findByComponentId(componentId));
    }

    @Override
    public CompletableFuture<Optional<Launching>> findByIdAsync(Long launchingId) {
        return CompletableFuture.supplyAsync(() -> launchingRepository.findById(launchingId));
    }

    @Override
    public CompletableFuture<Boolean> existsByComponentId(String componentId) {
        return CompletableFuture.supplyAsync(() -> launchingRepository.existsByComponentId(componentId));
    }

    @Override
    public List<String> getLaunchingsByComponentId(List<String> id) {
    if (id == null || id.isEmpty()) {
        return List.of(); // return empty list if no IDs provided
    }

    // Fetch launchings matching component IDs
    List<Launching> launchings = launchingRepository.findByComponentIdIn(id);

    // Map to their String IDs
    return launchings.stream()
                     .map(Launching::getId)
                     .map(String::valueOf)
                     .collect(Collectors.toList());
    }
}

