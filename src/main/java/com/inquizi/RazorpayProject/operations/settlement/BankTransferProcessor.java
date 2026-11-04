package com.inquizi.RazorpayProject.operations.settlement;

import com.inquizi.RazorpayProject.common.entity.Money;
import com.inquizi.RazorpayProject.operations.settlement.dto.BankTransferResult;

import java.util.UUID;

public interface BankTransferProcessor {

    BankTransferResult initiate(UUID settlementId, UUID merchantId, Money amount,
                                String bankAccount, String ifsc);
}
