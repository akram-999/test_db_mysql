package com.provinceberkane.s_phase_launching.entreprise;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrepriseRepository extends JpaRepository<Enterprise, Long> {
}
