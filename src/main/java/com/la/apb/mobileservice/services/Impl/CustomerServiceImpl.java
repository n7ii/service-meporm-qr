package com.la.apb.mobileservice.services.Impl;

import com.la.apb.mobileservice.model.default_res.HeaderRes;
import com.la.apb.mobileservice.model.default_res.InitializeRes;
import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.model.dto.CustomerReq;
import com.la.apb.mobileservice.model.dto.CustomerRes;
import com.la.apb.mobileservice.services.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final RestTemplate restTemplate;
    private final InitializeRes initializeRes;

    @Value("${customer.api.base-url}")
    private String customerApiBaseUrl;

    @Value("${customer.api.info-endpoint}")
    private String customerInfoEndpoint;

    @Override
    public ResultRes<?> getCustomerInfo(CustomerReq request) {
        String requestId = java.util.UUID.randomUUID().toString().substring(0, 8);
        log.info("[{}] ===== GET CUSTOMER INFO REQUEST START =====", requestId);
        log.info("[{}] Request - customerId: {}, tel: {}", requestId, request.getCustomerId(), request.getTel());

        try {
            String url = customerApiBaseUrl + customerInfoEndpoint;
            log.info("[{}] Calling Customer API: {}", requestId, url);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<CustomerReq> entity = new HttpEntity<>(request, headers);

            ResponseEntity<CustomerRes> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    CustomerRes.class);

            CustomerRes responseBody = response.getBody();
            log.info("[{}] Customer API Response - Status: {}, Body: {}", requestId, response.getStatusCode(),
                    responseBody);

            // Check HTTP status code for success (2xx range)
            if (response.getStatusCode().is2xxSuccessful()) {
                log.info("[{}] Customer info retrieved successfully", requestId);
                final HeaderRes header = initializeRes.initializeIsSuccess01("0000",
                        "Customer info retrieved successfully");
                return new ResultRes<>(header, responseBody);
            } else {
                log.warn("[{}] Failed to get customer info - HTTP Status: {}", requestId, response.getStatusCode());
                final HeaderRes header = initializeRes.initializeError04WithReceiveCode("4000", "",
                        "Failed to get customer info");
                return new ResultRes<>(header, responseBody);
            }

        } catch (HttpClientErrorException e) {
            log.error("[{}] Client error calling Customer API: {} - {}", requestId, e.getStatusCode(),
                    e.getResponseBodyAsString());
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("4000",
                    e.getStatusCode().toString(), "Failed to get customer info");
            return new ResultRes<>(header, null);
        } catch (HttpServerErrorException e) {
            log.error("[{}] Server error calling Customer API: {} - {}", requestId, e.getStatusCode(),
                    e.getResponseBodyAsString());
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Customer service is temporarily unavailable");
            return new ResultRes<>(header, null);
        } catch (Exception e) {
            log.error("[{}] Unexpected error getting customer info", requestId, e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "System error occurred while getting customer information");
            return new ResultRes<>(header, null);
        }
    }
}
