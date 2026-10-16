package com.inquizi.RazorpayProject.operations.entity;

import com.inquizi.RazorpayProject.common.entity.BaseEntity;
import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable
public class SettlementPaymentId extends BaseEntity {
    private UUID settlementId;

    private UUID paymentId;

}
