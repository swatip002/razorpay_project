package com.inquizi.RazorpayProject.payment.config;

import com.inquizi.RazorpayProject.common.enums.PaymentMethod;
import com.inquizi.RazorpayProject.payment.gateway.PaymentAdapter;
import com.inquizi.RazorpayProject.payment.gateway.adapter.CardPaymentAdapter;
import com.inquizi.RazorpayProject.payment.gateway.adapter.NetBankingAdapter;
import com.inquizi.RazorpayProject.payment.gateway.adapter.UpiPaymentAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class PaymentAdapterConfig {

    @Bean
    public Map<PaymentMethod, PaymentAdapter> paymentAdapters(){
        return Map.of(
                PaymentMethod.CARD, new CardPaymentAdapter(),
                PaymentMethod.NETBANKING, new NetBankingAdapter(),
                PaymentMethod.UPI, new UpiPaymentAdapter()
        );
    }
}
