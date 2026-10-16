package com.inquizi.RazorpayProject.merchant.dto.response;

import com.inquizi.RazorpayProject.common.enums.Environment;

import java.util.UUID;

public record ApiKeyCreateResponse(
        UUID id,
        String keyId,
        String keySecret,
        Environment environment
) {
}
