package com.inquizi.RazorpayProject.payment.repository;

import com.inquizi.RazorpayProject.operations.entity.SettlementPayment;
import com.inquizi.RazorpayProject.operations.entity.SettlementPaymentId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SettlementPaymentRepository extends JpaRepository<SettlementPayment, SettlementPaymentId> {
}
