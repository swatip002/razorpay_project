package com.inquizi.RazorpayProject.merchant.service;

import com.inquizi.RazorpayProject.common.dto.WebhookTarget;
import com.inquizi.RazorpayProject.merchant.dto.request.UpdateWebhookConfigRequest;
import com.inquizi.RazorpayProject.merchant.dto.response.WebhookConfigResponse;

import java.util.List;
import java.util.UUID;

public interface WebhookConfigService {

    WebhookConfigResponse create(UUID merchantId, UpdateWebhookConfigRequest request);

    List<WebhookConfigResponse> list(UUID merchantId);

    WebhookConfigResponse getById(UUID merchantId, UUID configId);

    WebhookConfigResponse update(UUID merchantId, UUID configId, UpdateWebhookConfigRequest request);

    void delete(UUID merchantId, UUID configId);

    //List<WebhookTarget> getActiveConfigsForEvent(UUID merchantId, String eventType);
}
