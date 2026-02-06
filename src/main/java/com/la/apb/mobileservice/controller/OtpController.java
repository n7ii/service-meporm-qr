package com.la.apb.mobileservice.controller;

import com.la.apb.mobileservice.model.Otp_dto.OtpRequestDto;
import com.la.apb.mobileservice.model.Otp_dto.OtpVerifyRequestDto;
import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.services.OtpService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/otp")
@RequiredArgsConstructor
@Slf4j
@Api(tags = "OTP Controller")
public class OtpController {

    private final OtpService otpService;

    /**
     * Send OTP to user
     * POST /api/v1/otp/send
     */
    @PostMapping("/send")
    @ApiOperation(value = "Send OTP", notes = "Send OTP code to user's phone number")
    public ResultRes<?> sendOtp(@RequestBody @Validated OtpRequestDto request) {
        log.info("POST /api/v1/otp/send - phoneNumber: {}", request.getTel());
        return otpService.sendOtp(request);
    }

    /**
     * Verify OTP code
     * POST /api/v1/otp/verify
     */
    @PostMapping("/verify")
    @ApiOperation(value = "Verify OTP", notes = "Verify the OTP code entered by user")
    public ResultRes<?> verifyOtp(@RequestBody @Validated OtpVerifyRequestDto request) {
        log.info("POST /api/v1/otp/verify - phoneNumber: {}", request.getTel());
        return otpService.verifyOtp(request);
    }
}
