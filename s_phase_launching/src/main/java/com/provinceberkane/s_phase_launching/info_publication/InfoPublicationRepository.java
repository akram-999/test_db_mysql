package com.provinceberkane.s_phase_launching.info_publication;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InfoPublicationRepository extends JpaRepository<InfoPublication, Long> {

    // Optional: Find all publications by Launching ID
    List<InfoPublication> findByLaunchingId(Long launchingId);
}
