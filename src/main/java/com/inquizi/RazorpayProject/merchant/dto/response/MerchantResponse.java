package com.inquizi.RazorpayProject.merchant.dto.response;

import com.inquizi.RazorpayProject.common.enums.BusinessType;
import com.inquizi.RazorpayProject.common.enums.MerchantStatus;

import java.util.UUID;

public record MerchantResponse(
        UUID id,
        String name,
        String email,
        String businessName,
        BusinessType businessType,
        MerchantStatus merchantStatus
) {
}
