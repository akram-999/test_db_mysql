
package com.provinceberkane.s_phase_launching.launching;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LaunchingRepository extends JpaRepository<Launching, Long> {

    Optional<Launching> findByComponentId(String componentId);

    boolean existsByComponentId(String componentId);

    List<Launching> findByComponentIdIn(List<String> componentId);
}
