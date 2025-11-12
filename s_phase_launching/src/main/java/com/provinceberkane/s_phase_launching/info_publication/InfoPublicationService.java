package com.provinceberkane.s_phase_launching.info_publication;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import java.util.List;
@Service
@AllArgsConstructor
public class InfoPublicationService {

    private final InfoPublicationRepository infoPublicationRepository;

    public List<InfoPublication> getByLaunchingId(Long launchingId) {
        return infoPublicationRepository.findByLaunchingId(launchingId);
    }

    public InfoPublication save(InfoPublication publication) {
        return infoPublicationRepository.save(publication);
    }
}
