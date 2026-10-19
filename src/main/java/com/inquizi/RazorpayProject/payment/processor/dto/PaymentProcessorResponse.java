package com.inquizi.RazorpayProject.payment.processor.dto;

public interface PaymentProcessorResponse{

    record Pending (String processorReference) implements PaymentProcessorResponse {}
    record Success (String processorReference, String bankReference) implements PaymentProcessorResponse {}
    record Failure (String errorCode, String errorDescription) implements PaymentProcessorResponse {}
}
