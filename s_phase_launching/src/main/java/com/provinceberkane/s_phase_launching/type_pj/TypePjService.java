package com.provinceberkane.s_phase_launching.type_pj;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public interface TypePjService {

    CompletableFuture<TypePj> saveAsync(TypePj typePj);
    CompletableFuture<List<TypePj>> getAllAsync() throws InterruptedException;

}
