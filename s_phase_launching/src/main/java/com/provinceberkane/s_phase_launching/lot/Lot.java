package com.provinceberkane.s_phase_launching.lot;

import com.provinceberkane.s_phase_launching.entreprise.Enterprise;
import com.provinceberkane.s_phase_launching.launching.Launching;
import com.provinceberkane.s_phase_launching.mode_passation.ModePassation;
import com.provinceberkane.s_phase_launching.type_pj.TypePj;
import com.provinceberkane.s_phase_launching.dto.Pj;
import com.fasterxml.jackson.annotation.JsonBackReference;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "lots")
public class Lot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ✅ Changed from String to Long (auto-increment for MySQL)

    @Schema(description = "Intitulée")
    @Column(name = "titled")
    private String titled;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "launching_id")
    private Launching launching;

    @Column(name = "number_lot")
    private String numberLot;

    @Column(name = "estimate_ttc_figure")
    private double estimateTtcFigure;

    @Column(name = "estimation_ttc_label")
    private String estimationTtcLabel;

    @Column(name = "estimate_ttc_pj")
    private double estimateTtcPj;

    @Column(name = "amount_provisional_deposit_figure")
    private double amountProvisionalDepositFigure;

    @Column(name = "amount_provisional_deposit_label")
    private String amountProvisionalDepositLabel;

    @Column(name = "date_visit_places")
    private String dateVisitPlaces;

    @Column(name = "rate_penalties_delay_percentage")
    private double ratePenaltiesDelayPercentage;

    @Column(name = "rate_penalty_late_label")
    private String ratePenaltyLateLabel;

    @Column(name = "index_revision_price_index1")
    private String indexRevisionPriceIndex1;

    @Column(name = "index_revision_price_index2")
    private String indexRevisionPriceIndex2;

    @Column(name = "opening_date_of_the_folds")
    private String openingDateOfTheFolds;

    @Column(name = "attribution_date")
    private String attributionDate;

    @JsonBackReference
    @Schema(description = "Entreprise")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "enterprise_id") // ✅ Foreign key to enterprise table
    private Enterprise enterprise;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "type_pj_id")
    private TypePj typePj;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "mode_passation_id")
    private ModePassation modePassation;

    @com.fasterxml.jackson.annotation.JsonManagedReference
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "lot")
    private java.util.List<Pj> pjs;

    @Column(name = "initial_march_amount")
    private double initialMarchAmount;

    @Column(name = "initial_amount_committed")
    private double initialAmountCommitted;

    @Schema(description = "Numéro de marché")
    @Column(name = "numb_march")
    private String numbMarch;

    @Column(name = "delay_execute_day")
    private String delayExecuteDay;

    @Column(name = "prev_start_date")
    private String prevStartDate;

    @Column(name = "date_visa_treasurer")
    private String dateVisaTreasurer;

    @Column(name = "approval_date")
    private String approvalDate;

    @Column(name = "tva")
    private Double Tva;

    @Column(name = "opinion")
    private String opinion;

    @Column(name = "opening_report")
    private String openingReport;

    @Column(name = "cps")
    private String cps;

    @Column(name = "treasurer_rejections")
    private String treasurerRejections;

    @Column(name = "detailed_price_schedule")
    private String detailedPriceSchedule;

    @Column(name = "architect_estimate")
    private String architectEstimate;

    @Column(name = "others")
    private String others;

    @Column(name = "physical_advancement_rate")
    private Double physicalAdvancementRate;

    @Column(name = "consumed_budget_b_rate")
    private Double consumedBudgetBRate;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
