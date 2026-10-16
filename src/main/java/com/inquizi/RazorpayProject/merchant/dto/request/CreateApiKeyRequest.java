package com.inquizi.RazorpayProject.merchant.dto.request;

import com.inquizi.RazorpayProject.common.enums.Environment;

public record CreateApiKeyRequest(
        Environment environment
) {
}
