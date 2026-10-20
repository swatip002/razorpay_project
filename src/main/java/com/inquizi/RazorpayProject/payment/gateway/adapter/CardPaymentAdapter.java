package com.inquizi.RazorpayProject.payment.gateway.adapter;

import com.inquizi.RazorpayProject.payment.gateway.PaymentAdapter;
import com.inquizi.RazorpayProject.payment.gateway.dto.PaymentRequest;
import com.inquizi.RazorpayProject.payment.gateway.dto.PaymentResult;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CardPaymentAdapter implements PaymentAdapter {
    @Override
    public PaymentResult initiate(PaymentRequest request) {
        return null;
    }

    @Override
    public PaymentResult capture(UUID paymentId) {
        return null;
    }
}
