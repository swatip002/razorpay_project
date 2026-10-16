package com.inquizi.RazorpayProject.payment.service;

import com.inquizi.RazorpayProject.payment.dto.request.CreateOrderRequest;
import com.inquizi.RazorpayProject.payment.dto.response.OrderResponse;
import com.inquizi.RazorpayProject.payment.dto.response.PaymentResponse;
import com.inquizi.RazorpayProject.payment.entity.OrderRecord;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    OrderResponse create(UUID merchantId, CreateOrderRequest request);

    OrderResponse getById(UUID merchantId, UUID orderId);

    List<PaymentResponse> listPayments(UUID merchantId, UUID orderId);

    OrderResponse cancel(UUID merchantId, UUID orderId);
}
