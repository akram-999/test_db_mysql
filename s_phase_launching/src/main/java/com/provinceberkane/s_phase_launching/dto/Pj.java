package com.provinceberkane.s_phase_launching.dto;

import com.provinceberkane.s_phase_launching.type_pj.TypePj;
import com.provinceberkane.s_phase_launching.lot.Lot;
import com.fasterxml.jackson.annotation.JsonBackReference;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "pj")
public class Pj {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Changed from String to Long for MySQL auto-increment

    @Column(name = "label")
    private String label;

    @Schema(description = "Lien")
    @Column(name = "path")
    private String path;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "type_pj_id") // foreign key column
    @Schema(description = "Type Piéce join")
    private TypePj typePj;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "lot_id")
    private Lot lot;
}
