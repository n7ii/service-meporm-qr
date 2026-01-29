package com.la.apb.mobileservice.model.custom_res;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class APIInquiryResDTO<T> {
    private String status;
    private String message;
    private String time;
    private String txnReferenceId;
    private String benAccountName;
    private String benAccountCcy;
    private String purposeRequired;
    private T feeList;

    @JsonProperty("response")
    private Object response;
}
