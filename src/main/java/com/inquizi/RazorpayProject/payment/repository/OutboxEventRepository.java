package com.inquizi.RazorpayProject.payment.repository;

import com.inquizi.RazorpayProject.common.enums.OutboxStatus;
import com.inquizi.RazorpayProject.payment.entity.OutboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OutboxEventRepository extends JpaRepository<OutboxEvent, UUID> {
    List<OutboxEvent> findByStatusOrderByCreatedAtAsc(OutboxStatus status);
}
