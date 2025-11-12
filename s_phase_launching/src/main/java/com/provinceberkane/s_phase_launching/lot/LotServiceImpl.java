package com.provinceberkane.s_phase_launching.lot;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
@AllArgsConstructor
@Slf4j

public class LotServiceImpl implements LotService {

    private final LotRepository lotRepository;

    @Override
    public CompletableFuture<Lot> saveAsync(Lot lot) {
        return CompletableFuture.supplyAsync(() -> lotRepository.save(lot));
    }

    @Override
    public CompletableFuture<List<Lot>> getAllAsync() {
        final long start = System.currentTimeMillis();
        log.info("Request to get a list of Lots");
        List<Lot> lots = lotRepository.findAll();
        log.info("Elapsed time: {}", (System.currentTimeMillis() - start));
        return CompletableFuture.supplyAsync(() -> lots);
    }

    @Override
    public CompletableFuture<Optional<Lot>> getById(Long id) {
        return CompletableFuture.supplyAsync(() -> lotRepository.findById(id));
    }

    @Override
    public CompletableFuture<List<Lot>> findByLaunchingId(Long id) {
        return CompletableFuture.supplyAsync(() -> lotRepository.findByLaunchingId(id));
    }

    @Override
    public CompletableFuture<Page<Lot>> findByTitledContainingIgnoreCase(String title, Pageable pageable) {
        if (title != null && !title.isBlank()) {
            return CompletableFuture.supplyAsync(() -> lotRepository.findByTitledContainingIgnoreCase(title, pageable));
        } else {
            return CompletableFuture.supplyAsync(() -> lotRepository.findAll(pageable));
        }
    }

    @Override
    public CompletableFuture<List<Lot>> findByEnterpriseId(Long enterpriseId) {
        return CompletableFuture.supplyAsync(() -> lotRepository.findByEnterprise_Id(enterpriseId));
    }

    @Override
    public CompletableFuture<Page<Lot>> findByEnterpriseId(Long enterpriseId, Pageable pageable) {
        return CompletableFuture.supplyAsync(() -> lotRepository.findByEnterprise_Id(enterpriseId, pageable));
    }

    @Override
    public CompletableFuture<Page<Lot>> findByLaunchingIdIn(List<Long> launchingIds, Pageable pageable) {
        return CompletableFuture.supplyAsync(() -> lotRepository.findByLaunchingIdIn(launchingIds, pageable));
    }

    public Optional<Lot> updateLot(Lot lotNew) {
        Optional<Lot> lotOpt = lotRepository.findById(lotNew.getId());
        if (lotOpt.isPresent()) {
            Lot lot = lotOpt.get();
            // Copy all updatable fields
            lot.setTitled(lotNew.getTitled());
            lot.setLaunching(lotNew.getLaunching());
            lot.setNumberLot(lotNew.getNumberLot());
            lot.setEstimateTtcFigure(lotNew.getEstimateTtcFigure());
            lot.setEstimationTtcLabel(lotNew.getEstimationTtcLabel());
            lot.setEstimateTtcPj(lotNew.getEstimateTtcPj());
            lot.setAmountProvisionalDepositFigure(lotNew.getAmountProvisionalDepositFigure());
            lot.setAmountProvisionalDepositLabel(lotNew.getAmountProvisionalDepositLabel());
            lot.setDateVisitPlaces(lotNew.getDateVisitPlaces());
            lot.setRatePenaltiesDelayPercentage(lotNew.getRatePenaltiesDelayPercentage());
            lot.setRatePenaltyLateLabel(lotNew.getRatePenaltyLateLabel());
            lot.setIndexRevisionPriceIndex1(lotNew.getIndexRevisionPriceIndex1());
            lot.setIndexRevisionPriceIndex2(lotNew.getIndexRevisionPriceIndex2());
            lot.setOpeningDateOfTheFolds(lotNew.getOpeningDateOfTheFolds());
            lot.setAttributionDate(lotNew.getAttributionDate());
            lot.setEnterprise(lotNew.getEnterprise());
            lot.setInitialMarchAmount(lotNew.getInitialMarchAmount());
            lot.setInitialAmountCommitted(lotNew.getInitialAmountCommitted());
            lot.setNumbMarch(lotNew.getNumbMarch());
            lot.setDelayExecuteDay(lotNew.getDelayExecuteDay());
            lot.setPrevStartDate(lotNew.getPrevStartDate());
            lot.setDateVisaTreasurer(lotNew.getDateVisaTreasurer());
            lot.setApprovalDate(lotNew.getApprovalDate());
            lot.setTva(lotNew.getTva());
            lot.setOpinion(lotNew.getOpinion());
            lot.setOpeningReport(lotNew.getOpeningReport());
            lot.setCps(lotNew.getCps());
            lot.setTreasurerRejections(lotNew.getTreasurerRejections());
            lot.setDetailedPriceSchedule(lotNew.getDetailedPriceSchedule());
            lot.setArchitectEstimate(lotNew.getArchitectEstimate());
            lot.setOthers(lotNew.getOthers());
            lot.setPhysicalAdvancementRate(lotNew.getPhysicalAdvancementRate());
            lot.setConsumedBudgetBRate(lotNew.getConsumedBudgetBRate());
            // Do not update id, createdAt, updatedAt
            lotRepository.save(lot);
            return Optional.of(lot);
        } else {
            return Optional.empty();
        }
    }

    void deleteById(Long id) {
        lotRepository.deleteById(id);
    }

}
