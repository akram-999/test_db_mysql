package com.provinceberkane.s_phase_launching.mode_passation;

import com.provinceberkane.s_phase_launching.dto.TypeEtude;
import com.provinceberkane.s_phase_launching.lot.Lot;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "mode_passation")
public class ModePassation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ✅ Changed from String to Long (auto-increment)

    @Column(name = "label", nullable = false)
    private String label;

    // ✅ If TypeEtude is an Enum
    @ElementCollection(targetClass = TypeEtude.class)
    @CollectionTable(
            name = "mode_passation_type_etudes",
            joinColumns = @JoinColumn(name = "mode_passation_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "type_etude")
    private List<TypeEtude> typeEtudes;

    @JsonManagedReference
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "modePassation")
    private List<Lot> lots;
}
