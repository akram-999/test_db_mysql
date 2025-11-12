package com.provinceberkane.s_phase_launching.lot;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LotRepository extends JpaRepository<Lot, Long> {
    List<Lot> findByLaunchingId(Long launchingId);
    void deleteById (Long id);

    Page<Lot> findByTitledContainingIgnoreCase(String titled,Pageable pageable);
    List<Lot> findByEnterprise_Id(Long enterpriseId);
    Page<Lot> findByEnterprise_Id(Long enterpriseId,Pageable pageable);
    Page<Lot> findByLaunchingIdIn(List<Long> launchingIds,Pageable pageable);
}
