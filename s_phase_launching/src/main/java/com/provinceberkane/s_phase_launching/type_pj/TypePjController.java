package com.provinceberkane.s_phase_launching.type_pj;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@AllArgsConstructor
@RequestMapping("/document-types")
public class TypePjController {

    private final TypePjServiceImpl typePjServiceImpl;

    @GetMapping
    public CompletableFuture<List<TypePj>> getAll() {
        return typePjServiceImpl.getAllAsync();
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    public CompletableFuture<TypePj> save(@RequestBody TypePj typePj) {
        return typePjServiceImpl.saveAsync(typePj);
    }

}
