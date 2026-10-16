package com.inquizi.RazorpayProject.payment.service;

import com.inquizi.RazorpayProject.payment.dto.request.CreateOrderRequest;
import com.inquizi.RazorpayProject.payment.dto.response.OrderResponse;

import java.util.UUID;

public interface OrderService {
    OrderResponse create(UUID merchantId, CreateOrderRequest request);
}
