package com.provinceberkane.s_phase_launching.info_publication;

import com.provinceberkane.s_phase_launching.dto.TypePublication;
import com.provinceberkane.s_phase_launching.launching.Launching;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "info_publication")
public class InfoPublication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_publication")
    private LocalDate datePublication;

    @Column(name = "label")
    private String label;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_mode_passation")
    private TypePublication typeModePassations;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "launching_phase_id")
    private Launching launching;
}
