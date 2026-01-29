package com.la.apb.mobileservice.services.Impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.la.apb.mobileservice.model.default_res.HeaderRes;
import com.la.apb.mobileservice.model.default_res.InitializeRes;
import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.services.BankService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@RequiredArgsConstructor
public class BankServiceImpl implements BankService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    private final InitializeRes initializeRes;

    @Value("${url.base.cross.bank}")

    private String baseUrl;

    @Override
    public ResultRes<?> getAllBank() {
        String url = this.baseUrl + "all/bank";
        try {
            ResponseEntity<String> responseEntity = restTemplate.getForEntity(url, String.class);
            JsonNode node = objectMapper.readTree(responseEntity.getBody());
            log.info("Successfully fetched all bank data");
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, node);
        } catch (Exception e) {
            log.error("Error fetching all bank data: {}", e.getMessage());
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching all bank data: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }
}
