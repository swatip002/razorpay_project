package com.inquizi.RazorpayProject.merchant.mapper;

import com.inquizi.RazorpayProject.merchant.dto.response.ApiKeyCreateResponse;
import com.inquizi.RazorpayProject.merchant.dto.response.ApiKeyResponse;
import com.inquizi.RazorpayProject.merchant.entity.ApiKey;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ApiKeyMapper {
    ApiKeyCreateResponse toCreateResponse(ApiKey apiKey);

    List<ApiKeyResponse> toResponseList(List<ApiKey> apiKeys);
}
