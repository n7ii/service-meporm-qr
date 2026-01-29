package com.la.apb.mobileservice.model.dump_data;

import java.util.List;

public class InquiryAPIResponse {
    private String status;
    private String message;
    private String time;
    private DataResponse dataResponse;

    // Getters and Setters

    public static class DataResponse {
        private String txnReferenceId;
        private OriginalMessage originalMessage;
        private String benAccountName;
        private String benAccountCcy;
        private int amount;
        private int purposeRequired;
        private String purpose;
        private List<Fee> feeList;

        // Getters and Setters
    }

    public static class OriginalMessage {
        private String senderUser;
        private String senderAccount;
        private String senderName;
        private String txnType;
        private String benAccount;
        private String benBank;
        private String remittanceReferenceId;
        private String time;

        // Getters and Setters
    }

    public static class Fee {
        private int from;
        private int feeAmount;

        // Getters and Setters
    }
}
