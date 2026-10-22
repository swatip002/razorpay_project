package com.inquizi.RazorpayProject.payment.controller;

import com.inquizi.RazorpayProject.merchant.security.MerchantContext;
import com.inquizi.RazorpayProject.payment.dto.request.PaymentInitRequest;
import com.inquizi.RazorpayProject.payment.dto.response.PaymentResponse;
import com.inquizi.RazorpayProject.payment.gateway.dto.PaymentRequest;
import com.inquizi.RazorpayProject.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final MerchantContext merchantContext;
    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> initiate(@Valid @RequestBody PaymentInitRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.initiate(merchantContext.getMerchantId(), request));
    }

    @PostMapping("/{paymentId}/capture")
    public ResponseEntity<PaymentResponse> capture(@PathVariable UUID paymentId){
        return ResponseEntity.ok(paymentService.capture(merchantContext.getMerchantId(), paymentId));
    }
}
