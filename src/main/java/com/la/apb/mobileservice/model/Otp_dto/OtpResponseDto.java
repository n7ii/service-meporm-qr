package com.la.apb.mobileservice.model.Otp_dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtpResponseDto {
    private boolean success;
    private String message;
    private String transactionId;

}
