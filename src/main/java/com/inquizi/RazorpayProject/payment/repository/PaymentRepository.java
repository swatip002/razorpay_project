package com.inquizi.RazorpayProject.payment.repository;

import com.inquizi.RazorpayProject.payment.entity.OrderRecord;
import com.inquizi.RazorpayProject.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {

    List<Payment> findByOrder_Id(OrderRecord order);

    Optional<Payment> findByIdAndMerchantId(UUID paymentId, UUID merchantId);
}
