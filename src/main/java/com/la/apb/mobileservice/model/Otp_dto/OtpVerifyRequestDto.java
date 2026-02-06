package com.la.apb.mobileservice.model.Otp_dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OtpVerifyRequestDto {
    @Schema(example = "MSP")
    private String channel; // Required - e.g., "MSP"
    @Schema(example = "555555")
    private String otp; // Required - OTP code
    @Schema(example = "+8562029181461")
    private String tel; // Required - Phone number with country code
}
