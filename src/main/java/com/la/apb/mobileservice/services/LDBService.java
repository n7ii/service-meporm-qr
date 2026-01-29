package com.la.apb.mobileservice.services;

import com.la.apb.mobileservice.model.custom_req.CalculateFeeReq;
import com.la.apb.mobileservice.model.custom_req.InquiryReqDTO;
import com.la.apb.mobileservice.model.custom_req.PaymentReqDTO;
import com.la.apb.mobileservice.model.default_res.ResultRes;
import org.springframework.data.domain.Pageable;

public interface LDBService {
    ResultRes<?> checkTrans(String referenceId);

    ResultRes<?> getInquiry(InquiryReqDTO reqDTO);

    ResultRes<?> getPayment(PaymentReqDTO reqDTO);

    ResultRes<?> getReportByUserId(String userId, String vendor, Pageable pageable);

    ResultRes<?> getCalculateFee(CalculateFeeReq reqDTO);
}
