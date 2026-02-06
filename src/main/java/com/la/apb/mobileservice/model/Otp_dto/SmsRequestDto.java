package com.la.apb.mobileservice.model.Otp_dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SmsRequestDto {
    private String activity;
    private String channel;
    private String message;
    private String tel;
}
