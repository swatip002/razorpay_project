package com.inquizi.RazorpayProject.payment.mapper;

import com.inquizi.RazorpayProject.payment.dto.response.OrderResponse;
import com.inquizi.RazorpayProject.payment.entity.OrderRecord;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {
    OrderResponse toResponse(OrderRecord orderRecord);
}
