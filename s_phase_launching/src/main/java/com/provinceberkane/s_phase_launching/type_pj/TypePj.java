package com.provinceberkane.s_phase_launching.type_pj;

import com.provinceberkane.s_phase_launching.dto.Pj;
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
@Table(name = "type_pj")
public class TypePj {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ✅ Changed from String to Long (auto-increment for MySQL)

    @Column(name = "label", nullable = false)
    private String label;

    @JsonManagedReference
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "typePj")
    private List<Pj> pjs;
}
