package com.la.apb.mobileservice.model.custom_req;

import lombok.Data;

@Data
public class InquiryAPIReqDTO {

    private String senderUser;

    private String senderAccount;

    private String senderName;

    private String senderType;

    private String txnType;

    private String benAccount;

    private String benBank;

    private String remittanceReferenceId;

    private String time;

}
