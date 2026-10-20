package com.inquizi.RazorpayProject.payment.stateMachine;


import com.inquizi.RazorpayProject.common.enums.PaymentActor;
import com.inquizi.RazorpayProject.common.enums.PaymentEvent;
import com.inquizi.RazorpayProject.common.enums.PaymentStatus;
import com.inquizi.RazorpayProject.payment.entity.Payment;
import com.inquizi.RazorpayProject.payment.entity.PaymentTransitionLog;
import com.inquizi.RazorpayProject.payment.repository.PaymentTransitionLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentTransitionService {

    private final PaymentTransitionLogRepository paymentTransitionLogRepository;
    private final PaymentStateMachine paymentStateMachine;

    public PaymentStatus apply(Payment payment, PaymentEvent event) {
        PaymentStatus next = paymentStateMachine.transition(payment.getStatus(), event);
        payment.setStatus(next);
        PaymentTransitionLog log = PaymentTransitionLog.builder()
                .payment(payment)
                .fromStatus(payment.getStatus())
                .event(event)
                .toStatus(next)
                .actor(PaymentActor.SYSTEM) //TODO: fetch merchant context to identify actor
                .occurredAt(LocalDateTime.now())
                .build();

        paymentTransitionLogRepository.save(log);
        return next;
    }
}
