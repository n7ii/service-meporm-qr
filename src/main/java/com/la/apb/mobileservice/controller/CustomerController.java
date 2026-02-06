package com.la.apb.mobileservice.controller;

import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.model.dto.CustomerReq;
import com.la.apb.mobileservice.services.CustomerService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
@Slf4j
@Api(tags = "Customer Controller")
public class CustomerController {

    private final CustomerService customerService;

    /**
     * Get customer information
     * POST /api/v1/customer/info
     */
    @PostMapping("/info")
    @ApiOperation(value = "Get Customer Info", notes = "Get customer information by customerId and tel")
    public ResultRes<?> getCustomerInfo(@RequestBody @Validated CustomerReq request) {
        log.info("POST /api/v1/customer/info - customerId: {}, tel: {}",
                request.getCustomerId(), request.getTel());
        return customerService.getCustomerInfo(request);
    }
}
