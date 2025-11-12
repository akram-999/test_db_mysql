package com.provinceberkane.s_phase_launching.launching;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@AllArgsConstructor
@RestController
@RequestMapping("/launching")

public class LaunchingController {

    private final LaunchingServiceImpl launchingServiceImpl;

    @GetMapping
    public CompletableFuture<List<Launching>> getAll() {
        return launchingServiceImpl.getAllAsync();
    }

    @GetMapping("by-component-id/{componentId}")
    public CompletableFuture<Optional<Launching>> getLaunchingByComponentId(@PathVariable String componentId) {
        return launchingServiceImpl.getLaunchingByComponentIdAsync(componentId);
    }

    @GetMapping("/{launchingId}")
    public CompletableFuture<Optional<Launching>> findByIdAsync(@PathVariable Long launchingId){
        return launchingServiceImpl.findByIdAsync(launchingId);
    }

    @GetMapping("/if-exist-by-component-id/{componentId}")
    public CompletableFuture<Boolean> existsByComponentId(@PathVariable String componentId){
        return launchingServiceImpl.existsByComponentId(componentId);
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    public CompletableFuture<Launching> save(@RequestBody Launching launching) {
        return  launchingServiceImpl.saveAsync(launching);
    }

    @GetMapping("/get-launchings-by-component-id")
    public List<String> getLaunchingsByComponentId(@RequestParam List<String> componentid) {
        return launchingServiceImpl.getLaunchingsByComponentId(componentid);
    }


}