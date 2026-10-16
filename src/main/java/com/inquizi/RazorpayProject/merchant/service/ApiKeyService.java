package com.inquizi.RazorpayProject.merchant.service;

import com.inquizi.RazorpayProject.merchant.dto.request.CreateApiKeyRequest;
import com.inquizi.RazorpayProject.merchant.dto.response.ApiKeyCreateResponse;
import com.inquizi.RazorpayProject.merchant.dto.response.ApiKeyResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public interface ApiKeyService {

    ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request);

    List<ApiKeyResponse> listByMerchant(UUID merchantId);

    void revoke(UUID merchantId, UUID keyId);

    @Nullable ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId);
}
