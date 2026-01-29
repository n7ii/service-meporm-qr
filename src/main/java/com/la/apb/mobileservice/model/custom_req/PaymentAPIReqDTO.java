package com.la.apb.mobileservice.model.custom_req;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentAPIReqDTO {
    private String senderUser;
    private String senderAccount;
    private String senderName;
    private String senderType;
    private String txnType;
    private String benAccount;
    private String benBank;
    private String remittanceReferenceId;
    private String time;
    private BigDecimal amount;
    private BigDecimal fee;
    private String currency;
    private String purpose;
    private String txnReferenceId;
}
