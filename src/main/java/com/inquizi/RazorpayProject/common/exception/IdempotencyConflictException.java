package com.inquizi.RazorpayProject.common.exception;

public class IdempotencyConflictException extends RuntimeException {
    public IdempotencyConflictException(String message)
    {
        super(message);
    }
}
