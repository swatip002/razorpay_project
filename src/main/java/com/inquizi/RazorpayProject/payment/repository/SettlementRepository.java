package com.inquizi.RazorpayProject.payment.repository;

import com.inquizi.RazorpayProject.common.enums.SettlementStatus;
import com.inquizi.RazorpayProject.operations.entity.Settlement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SettlementRepository extends JpaRepository<Settlement, UUID> {
    List<Settlement> findByStatus(SettlementStatus settlementStatus);
}
