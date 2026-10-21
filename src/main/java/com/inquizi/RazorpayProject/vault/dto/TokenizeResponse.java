package com.inquizi.RazorpayProject.vault.dto;

import com.inquizi.RazorpayProject.common.enums.CardBrand;

public record TokenizeResponse(
        String token,
        String lastFour,
        CardBrand brand,
        Integer expiryMonth,
        Integer expiryYear
) {
}
