package com.la.apb.mobileservice.model.custom_res;

import lombok.Data;

@Data
public class PaymentResponseDTO {

    private String statusTrans;
    private String time;
    private String referenceId;
    private String txnReferenceId;
    private boolean shouldRevert;

}
