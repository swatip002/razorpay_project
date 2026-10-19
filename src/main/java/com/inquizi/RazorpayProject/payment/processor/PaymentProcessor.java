package com.inquizi.RazorpayProject.payment.processor;

import com.inquizi.RazorpayProject.payment.processor.dto.PaymentProcessorRequest;
import com.inquizi.RazorpayProject.payment.processor.dto.PaymentProcessorResponse;

public interface PaymentProcessor {

    PaymentProcessorResponse charge(PaymentProcessorRequest request);
}
