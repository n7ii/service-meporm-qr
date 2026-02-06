package com.la.apb.mobileservice.services.Impl;

import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.model.Otp_dto.OtpRequestDto;
import com.la.apb.mobileservice.model.Otp_dto.OtpResponseDto;
import com.la.apb.mobileservice.model.Otp_dto.OtpVerifyRequestDto;
import com.la.apb.mobileservice.model.Otp_dto.OtpVerifyResponseDto;
import com.la.apb.mobileservice.model.default_res.HeaderRes;
import com.la.apb.mobileservice.model.default_res.InitializeRes;
import com.la.apb.mobileservice.services.OtpService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    private final RestTemplate restTemplate;
    private final InitializeRes initializeRes;

    @Value("${otp.api.base-url}")
    private String otpApiBaseUrl;

    @Value("${otp.api.send-endpoint}")
    private String sendOtpEndpoint;

    @Value("${otp.api.verify-endpoint}")
    private String verifyOtpEndpoint;

    @Override
    public ResultRes<?> sendOtp(OtpRequestDto request) {
        try {
            String url = otpApiBaseUrl + sendOtpEndpoint;
            log.info("Calling OTP API to send OTP: {}", url);

            HttpHeaders headers = createHeaders();
            HttpEntity<OtpRequestDto> entity = new HttpEntity<>(request, headers);

            ResponseEntity<OtpResponseDto> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    OtpResponseDto.class);

            OtpResponseDto responseBody = response.getBody();
            log.info("OTP API Response - Status: {}, Body: {}", response.getStatusCode(), responseBody);

            // Check HTTP status code for success (2xx range)
            if (response.getStatusCode().is2xxSuccessful()) {
                log.info("OTP sent successfully - HTTP Status: {}", response.getStatusCode());
                final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "OTP sent successfully");
                return new ResultRes<>(header, responseBody);
            } else {
                log.warn("Failed to send OTP - HTTP Status: {}", response.getStatusCode());
                final HeaderRes header = initializeRes.initializeError04WithReceiveCode("4000", "",
                        "Failed to send OTP");
                return new ResultRes<>(header, responseBody);
            }

        } catch (HttpClientErrorException e) {
            log.error("Client error calling OTP API: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("4000",
                    e.getStatusCode().toString(), "Failed to send OTP");
            return new ResultRes<>(header, null);
        } catch (HttpServerErrorException e) {
            log.error("Server error calling OTP API: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "OTP service is temporarily unavailable");
            return new ResultRes<>(header, null);
        } catch (Exception e) {
            log.error("Unexpected error sending OTP", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "System error occurred while sending OTP");
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> verifyOtp(OtpVerifyRequestDto request) {
        String requestId = java.util.UUID.randomUUID().toString().substring(0, 8);
        log.info("[{}] ===== VERIFY OTP REQUEST START =====", requestId);
        log.info("[{}] Request details - channel: {}, tel: {}, otp: {}",
                requestId, request.getChannel(), request.getTel(), request.getOtp() != null ? "***" : "null");

        try {
            String url = otpApiBaseUrl + verifyOtpEndpoint;
            log.info("[{}] Calling OTP API to verify OTP: {}", requestId, url);

            HttpHeaders headers = createHeaders();
            HttpEntity<OtpVerifyRequestDto> entity = new HttpEntity<>(request, headers);

            ResponseEntity<OtpVerifyResponseDto> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    OtpVerifyResponseDto.class);

            OtpVerifyResponseDto responseBody = response.getBody();
            log.info("[{}] OTP Verification API Response - Status: {}, Body: {}", requestId, response.getStatusCode(),
                    responseBody);


            // Check HTTP status code for success (2xx range)
            if (response.getStatusCode().is2xxSuccessful()) {
                // Further check if OTP is verified (if response body contains verification
                // status)
                if (StringUtils.endsWithIgnoreCase("0000" , responseBody.getHeader().getCode())) {
                    log.info("[{}] OTP verified successfully", requestId);
                    final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "OTP verified successfully");
                    return new ResultRes<>(header, responseBody);
                } else {
                    // Use API message if available, otherwise use default message
                    String errorMessage = "Invalid OTP code";
                    if (responseBody != null && responseBody.getHeader().getMessage() != null
                            && !responseBody.getHeader().getMessage().isEmpty()) {
                        errorMessage = responseBody.getHeader().getMessage();
                        log.warn("[{}] OTP verification failed - API message: {}", requestId, errorMessage);
                    } else {
                        log.warn("[{}] OTP verification failed - Invalid OTP code (verified=false)", requestId);
                    }
                    final HeaderRes header = initializeRes.initializeError04WithReceiveCode("4001", "", errorMessage);
                    return new ResultRes<>(header, responseBody);
                }
            } else {
                log.warn("[{}] OTP verification failed - HTTP Status: {}", requestId, response.getStatusCode());
                final HeaderRes header = initializeRes.initializeError04WithReceiveCode("4000", "",
                        "OTP verification failed");
                return new ResultRes<>(header, responseBody);
            }

        } catch (HttpClientErrorException e) {
            log.error("[{}] Client error calling OTP verification API: {} - {}", requestId, e.getStatusCode(),
                    e.getResponseBodyAsString());
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("4000",
                    e.getStatusCode().toString(), "Failed to verify OTP");
            return new ResultRes<>(header, null);
        } catch (HttpServerErrorException e) {
            log.error("[{}] Server error calling OTP verification API: {} - {}", requestId, e.getStatusCode(),
                    e.getResponseBodyAsString());
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "OTP verification service is temporarily unavailable");
            return new ResultRes<>(header, null);
        } catch (Exception e) {
            log.error("[{}] Unexpected error verifying OTP", requestId, e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "System error occurred while verifying OTP");
            return new ResultRes<>(header, null);
        }
    }

    /**
     * Create HTTP headers for API calls
     *
     * @return HttpHeaders with content type and authentication
     */
    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        return headers;
    }
}