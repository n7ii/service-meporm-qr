package com.la.apb.mobileservice.services;

import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.model.dto.CustomerReq;

public interface CustomerService {

    /**
     * Get customer information by customerId and tel
     * 
     * @param request CustomerReq containing customerId and tel
     * @return ResultRes with customer information
     */
    ResultRes<?> getCustomerInfo(CustomerReq request);
}
