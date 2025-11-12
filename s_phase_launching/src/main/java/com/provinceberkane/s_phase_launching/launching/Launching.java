package com.provinceberkane.s_phase_launching.launching;

import com.provinceberkane.s_phase_launching.dto.TypeMarche;
import com.provinceberkane.s_phase_launching.info_publication.InfoPublication;
import com.provinceberkane.s_phase_launching.lot.Lot;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "launching_phase")
public class Launching {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Changed from String to Long for MySQL auto-increment ID

    @Schema(description = "Identifier for the component")
    @Column(name = "component_id")
    private String componentId;

    @Enumerated(EnumType.STRING)
    @Schema(description = "Type Marche")
    @Column(name = "type_marche")
    private TypeMarche typeMarche;

    @Column(name = "procurement_mode")
    private String procurementMode; 
    // changed from Object to String (MySQL doesn't support generic Object storage)

    @JsonManagedReference
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "launching")
    private List<InfoPublication> infoPublications;

    @JsonManagedReference
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "launching")
    private List<Lot> lots;

    @Column(name = "date_publication_pmmp")
    private String datePublicationPMMP;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "completed")
    private Boolean completed = false;
}
