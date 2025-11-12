package com.provinceberkane.s_phase_launching.mode_passation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModePassationRepository extends JpaRepository<ModePassation, Long> {
}