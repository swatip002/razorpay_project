package com.inquizi.RazorpayProject.payment.gateway;

import com.inquizi.RazorpayProject.payment.gateway.dto.PaymentRequest;
import com.inquizi.RazorpayProject.payment.gateway.dto.PaymentResult;

import java.util.UUID;

public interface PaymentAdapter {

    PaymentResult initiate(PaymentRequest request);

    PaymentResult capture(UUID paymentId);
}
