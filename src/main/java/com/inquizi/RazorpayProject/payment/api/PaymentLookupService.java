package com.inquizi.RazorpayProject.payment.api;

import com.inquizi.RazorpayProject.payment.entity.Payment;

import java.util.List;
import java.util.UUID;

public interface PaymentLookupService {

    List<Payment> findUnsettledCapturedPayments(UUID merchantId);
}
