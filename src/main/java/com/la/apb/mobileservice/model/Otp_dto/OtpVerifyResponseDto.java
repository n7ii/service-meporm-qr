package com.la.apb.mobileservice.model.Otp_dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class OtpVerifyResponseDto {
    @JsonProperty("header")
    private Header header;

    @JsonProperty("body")
    private Object body;

    /**
     * Header information for the OTP verification response
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Header {

        @JsonProperty("timestamp")
        private String timestamp;

        @JsonProperty("code")
        private String code;

        @JsonProperty("message")
        private String message;

        @JsonProperty("status")
        private String status;

        @JsonProperty("traceId")
        private String traceId;
    }
}
