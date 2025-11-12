package com.provinceberkane.s_phase_launching.entreprise;

import com.provinceberkane.s_phase_launching.dto.TypeEnterprise;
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
@Table(name = "enterprise")
public class Enterprise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Changed from String to Long for MySQL auto-increment ID

    @Column(name = "ice")
    private String ice;

    @Column(name = "iff")
    private String iff;

    @Column(name = "name")
    private String name;

    @Column(name = "owner_firstname")
    private String ownerFirstname;

    @Column(name = "owner_lastname")
    private String ownerLastname;

    @Column(name = "address")
    private String address;

    @Column(name = "email")
    private String email;

    @Column(name = "tel")
    private String tel;

    @Column(name = "fax")
    private String fax;

    @Column(name = "rib")
    private String rib;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private TypeEnterprise type; // Enum stored as String

    @JsonManagedReference
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "enterprise")
    private List<Lot> lots;
}
