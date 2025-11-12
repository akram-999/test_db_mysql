package com.provinceberkane.s_phase_launching.lot;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@AllArgsConstructor
@RestController
@RequestMapping("/lots")
public class LotController {

    private final LotServiceImpl lotServiceImpl;

    @GetMapping
    public CompletableFuture<List<Lot>> getAll() {
        return lotServiceImpl.getAllAsync();
    }

    @GetMapping("/{id}")
    CompletableFuture<Optional<Lot>> getById(@PathVariable Long id) throws InterruptedException {
        return lotServiceImpl.getById(id);
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    public CompletableFuture<Lot> save(@RequestBody Lot lot) {
        return lotServiceImpl.saveAsync(lot);
    }

    @GetMapping("/find-by-launching/{id}")
    public CompletableFuture<List<Lot>> findByLaunchingId(@PathVariable Long id) {
        return lotServiceImpl.findByLaunchingId(id);
    }

    @GetMapping("/find-by-title")
    public CompletableFuture<Page<Lot>> findByTitledContainingIgnoreCase(@RequestParam(required = false) String title,
            Pageable pageable) {
        String decodedTitle = (title != null) ? URLDecoder.decode(title, StandardCharsets.UTF_8) : null;
        return lotServiceImpl.findByTitledContainingIgnoreCase(decodedTitle, pageable);
    }

    @GetMapping("/by-enterprise")
    CompletableFuture<List<Lot>> findByEntrepriseId(@RequestParam Long enterpriseId) {
        return lotServiceImpl.findByEnterpriseId(enterpriseId);
    }

    @GetMapping("/by-enterprise-pageable/{enterpriseId}")
    public CompletableFuture<Page<Lot>> findByEnterpriseId(@PathVariable Long enterpriseId, Pageable pageable) {
        return lotServiceImpl.findByEnterpriseId(enterpriseId, pageable);
    }

    @PutMapping(value = "/update-lot/{id}", consumes = "application/json", produces = "application/json")
    public ResponseEntity<Lot> updateLot(@PathVariable Long id, @RequestBody Lot newLot) {
        newLot.setId(id);
        Optional<Lot> updated = lotServiceImpl.updateLot(newLot);
        return updated.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<Void> deleteLot(@PathVariable Long id) {
        lotServiceImpl.deleteById(id);
        return null;
    }

    @GetMapping("/page-by-launchungs/{launchingIds}")
    public CompletableFuture<Page<Lot>> findByLaunchingIdIn(@PathVariable List<Long> launchingIds,
            Pageable pageable) {
        return lotServiceImpl.findByLaunchingIdIn(launchingIds, pageable);
    }
}