package com.inquizi.RazorpayProject.merchant.mapper;

import com.inquizi.RazorpayProject.merchant.dto.request.MerchantSignupRequest;
import com.inquizi.RazorpayProject.merchant.dto.response.MerchantResponse;
import com.inquizi.RazorpayProject.merchant.entity.Merchant;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MerchantMapper {

    Merchant toEntityFromSignupRequest(MerchantSignupRequest request);
    MerchantResponse toResponse(Merchant merchant);
}
