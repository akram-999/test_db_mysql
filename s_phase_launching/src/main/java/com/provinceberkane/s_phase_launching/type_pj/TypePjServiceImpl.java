package com.provinceberkane.s_phase_launching.type_pj;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@AllArgsConstructor
@Slf4j
public class TypePjServiceImpl implements TypePjService{

    private final TypePjRepository typePjRepository;
    @Override
    public CompletableFuture<TypePj> saveAsync(TypePj typePj) {
        return CompletableFuture.supplyAsync(() -> typePjRepository.save(typePj));
    }

    @Override
    public CompletableFuture<List<TypePj>> getAllAsync() {
        final long start = System.currentTimeMillis();
        log.info("Request to get a list of TypePj");
        List<TypePj> typePjs = typePjRepository.findAll();
        log.info("Elapsed time: {}", (System.currentTimeMillis() - start));
        return CompletableFuture.supplyAsync(() -> typePjs);
    }
}
