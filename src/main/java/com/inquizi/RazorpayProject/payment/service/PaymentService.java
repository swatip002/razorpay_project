package com.inquizi.RazorpayProject.payment.service;

import com.inquizi.RazorpayProject.payment.dto.request.PaymentInitRequest;
import com.inquizi.RazorpayProject.payment.dto.response.PaymentResponse;

import java.util.UUID;

public interface PaymentService {

    PaymentResponse initiate(UUID merchantId, PaymentInitRequest request);

    PaymentResponse capture(UUID merchantId, UUID paymentId);
}
