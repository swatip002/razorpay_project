package com.inquizi.RazorpayProject.payment.gateway;

import com.inquizi.RazorpayProject.payment.gateway.dto.PaymentRequest;
import com.inquizi.RazorpayProject.payment.gateway.dto.PaymentResult;

public interface PaymentAdapter {

    PaymentResult initiate(PaymentRequest request);
}
