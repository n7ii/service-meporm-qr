package com.la.apb.mobileservice.model.custom_res;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class APIPaymentResDTO {
    private String status;
    private String message;
    private String time;
    private boolean shouldRevert;
    private String txnReferenceId;

    @JsonProperty("response")
    private Object response;
}
