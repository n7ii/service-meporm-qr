package com.la.apb.mobileservice.services;

import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.model.Otp_dto.OtpRequestDto;
import com.la.apb.mobileservice.model.Otp_dto.OtpVerifyRequestDto;

/**
 * Service interface for OTP operations
 */
public interface OtpService {

    /**
     * Send OTP to user
     *
     * @param request OTP request containing phone number and user ID
     * @return ResultRes with OTP send result
     */
    ResultRes<?> sendOtp(OtpRequestDto request);

    /**
     * Verify OTP
     *
     * @param request OTP verification request containing phone number, OTP code, and transaction ID
     * @return ResultRes with verification result
     */
    ResultRes<?> verifyOtp(OtpVerifyRequestDto request);
}