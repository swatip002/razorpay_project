package com.inquizi.RazorpayProject.operations.entity;

import com.inquizi.RazorpayProject.common.entity.BaseEntity;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.util.UUID;

@Embeddable
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SettlementPaymentId {
    private UUID settlementId;

    private UUID paymentId;

}
