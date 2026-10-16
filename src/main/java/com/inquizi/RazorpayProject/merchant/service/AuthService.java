package com.inquizi.RazorpayProject.merchant.service;

import com.inquizi.RazorpayProject.merchant.dto.request.MerchantSignupRequest;
import com.inquizi.RazorpayProject.merchant.dto.response.MerchantResponse;

public interface AuthService {
    MerchantResponse signup(MerchantSignupRequest request);
}
