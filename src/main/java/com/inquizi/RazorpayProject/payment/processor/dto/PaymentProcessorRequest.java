package com.inquizi.RazorpayProject.payment.processor.dto;

import com.inquizi.RazorpayProject.common.entity.Money;
import com.inquizi.RazorpayProject.common.enums.PaymentMethod;

import java.util.Map;

public record PaymentProcessorRequest(
        PaymentMethod method,
        Money amount,
        Map<String, Object> methodDetails
) {
}
