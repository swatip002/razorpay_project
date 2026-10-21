package com.inquizi.RazorpayProject.vault.service;

import com.inquizi.RazorpayProject.common.entity.Money;
import com.inquizi.RazorpayProject.payment.processor.dto.PaymentProcessorResponse;
import com.inquizi.RazorpayProject.vault.dto.TokenizeRequest;
import com.inquizi.RazorpayProject.vault.dto.TokenizeResponse;

import java.util.Map;
import java.util.UUID;

public interface VaultService {

    TokenizeResponse tokenize(TokenizeRequest request, UUID merchantId);

    PaymentProcessorResponse charge(UUID paymentId, String token, Money amount, Map<String, Object> methodDetails);
}
