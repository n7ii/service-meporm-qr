package com.la.apb.mobileservice.model.Otp_dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class OtpRequestDto {
    @Schema (example = "MSP LOGIN OTP")
    private String activity;
    @Schema (example = "MSP")
    private String channel;
    @Schema (example = "+8562029181461")
    private String tel;
}
