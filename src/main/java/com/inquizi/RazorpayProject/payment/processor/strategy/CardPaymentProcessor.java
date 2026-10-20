package com.inquizi.RazorpayProject.payment.processor.strategy;

import com.inquizi.RazorpayProject.payment.processor.PaymentProcessor;
import com.inquizi.RazorpayProject.payment.processor.dto.PaymentProcessorRequest;
import com.inquizi.RazorpayProject.payment.processor.dto.PaymentProcessorResponse;
import org.springframework.stereotype.Component;

@Component
public class CardPaymentProcessor implements PaymentProcessor {
    @Override
    public PaymentProcessorResponse charge(PaymentProcessorRequest request) {
        return null;
    }
}
