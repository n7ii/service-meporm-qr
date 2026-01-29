package com.la.apb.mobileservice.services.Impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.la.apb.mobileservice.model.custom_req.CalculateFeeReq;
import com.la.apb.mobileservice.model.custom_req.InquiryReqDTO;
import com.la.apb.mobileservice.model.custom_req.PaymentReqDTO;
import com.la.apb.mobileservice.model.default_res.HeaderRes;
import com.la.apb.mobileservice.model.default_res.InitializeRes;
import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.services.LDBService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@RequiredArgsConstructor
public class LDBServiceImpl implements LDBService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    private final InitializeRes initializeRes;

    @Value("${url.base.cross.bank}")
    private String baseUrl;

    @Override
    public ResultRes<?> checkTrans(String referenceId) {
        try {
            String url = baseUrl + "ldb/check/trans?referenceId=" + referenceId;
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            JsonNode res = objectMapper.readTree(response.getBody());
            log.info("Successfully checked transaction for referenceId: {}", referenceId);
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, res);
        } catch (Exception e) {
            log.error("Error checking transaction for referenceId: {}", referenceId, e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error checking transaction: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getInquiry(InquiryReqDTO reqDTO) {
        try {
            String url = baseUrl + "ldb/inquiry";
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, new HttpEntity<>(reqDTO),
                    String.class);
            JsonNode res = objectMapper.readTree(response.getBody());
            log.info("Successfully processed inquiry");
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, res);
        } catch (Exception e) {
            log.error("Error processing inquiry", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error processing inquiry: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getPayment(PaymentReqDTO reqDTO) {
        try {
            String url = baseUrl + "ldb/payment";
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, new HttpEntity<>(reqDTO),
                    String.class);
            JsonNode res = objectMapper.readTree(response.getBody());
            log.info("Successfully processed payment");
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, res);
        } catch (Exception e) {
            log.error("Error processing payment", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error processing payment: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getReportByUserId(String userId, String vendor, Pageable pageable) {
        try {
            String params = "page=" + pageable.getPageNumber() + "&size=" + pageable.getPageSize()
                    + "&status=ALL&userId=" + userId + "&vendor=" + vendor;
            String url = baseUrl + "ldb/report/userId?" + params;
            log.warn(url);
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            JsonNode res = objectMapper.readTree(response.getBody());
            log.info("Successfully fetched report for userId: {}", userId);
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, res);
        } catch (Exception e) {
            log.error("Error fetching report for userId: {}", userId, e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching report: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getCalculateFee(CalculateFeeReq reqDTO) {
        try {
            String url = baseUrl + "ldb/calculate";
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, new HttpEntity<>(reqDTO),
                    String.class);
            JsonNode res = objectMapper.readTree(response.getBody());
            log.info("Successfully calculated fee");
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, res);
        } catch (Exception e) {
            log.error("Error calculating fee", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error calculating fee: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }
}
