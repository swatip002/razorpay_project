package com.inquizi.RazorpayProject.payment.config;

import com.inquizi.RazorpayProject.common.enums.PaymentMethod;
import com.inquizi.RazorpayProject.payment.processor.PaymentProcessor;
import com.inquizi.RazorpayProject.payment.processor.strategy.CardPaymentProcessor;
import com.inquizi.RazorpayProject.payment.processor.strategy.NetBankingPaymentProcessor;
import com.inquizi.RazorpayProject.payment.processor.strategy.UpiPaymentProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@RequiredArgsConstructor
public class PaymentProcessorConfig {

    private final NetBankingPaymentProcessor netBankingPaymentProcessor;
    private final UpiPaymentProcessor upiPaymentProcessor;
    private final CardPaymentProcessor cardPaymentProcessor;

    @Bean
    public Map<PaymentMethod, PaymentProcessor> paymentProcessorMap() {
        return Map.of(
                PaymentMethod.CARD, cardPaymentProcessor,
                PaymentMethod.NETBANKING, netBankingPaymentProcessor,
                PaymentMethod.UPI, upiPaymentProcessor
        );
    }
}
