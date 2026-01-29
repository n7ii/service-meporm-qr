package com.la.apb.mobileservice.model.custom_res;

import lombok.Data;

@Data
public class InquiryResponseDTO {

    private String status;
    private String accountName;
    private String accountCcy;
    private String txnReferenceId;
    private String time;
    private String referenceId;
    private String message;

}
