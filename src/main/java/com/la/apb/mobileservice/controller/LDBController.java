package com.la.apb.mobileservice.controller;

import com.la.apb.mobileservice.model.custom_req.*;
import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.services.LDBService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
//@RequestMapping("ldb/")
@RequiredArgsConstructor
public class LDBController {

    private final LDBService ldbService;

    @GetMapping("check")
    public ResultRes<?> check(@RequestParam(defaultValue = "LDB20241211142845413") String referenceId) {
        return ldbService.checkTrans(referenceId);
    }

    @PostMapping("inquiry")
    public ResultRes<?> inquiry(@Valid @RequestBody InquiryReqNewDTO inquiryReqDTO) {
        InquiryReqDTO reqDTO = new InquiryReqDTO();

        reqDTO.setBranchId("400100");
        reqDTO.setTellerId("00100900");
        reqDTO.setSenderMethod("DD");
        reqDTO.setSenderAccount(inquiryReqDTO.getSenderAccount());
        reqDTO.setSenderName(inquiryReqDTO.getSenderName());
        reqDTO.setSenderCcy(inquiryReqDTO.getSenderCcy());
        reqDTO.setSenderPhotoPath(inquiryReqDTO.getSenderPhotoPath());
        reqDTO.setChannel(inquiryReqDTO.getChannel());
        reqDTO.setSenderUser(inquiryReqDTO.getSenderUser());
        reqDTO.setToAccount(inquiryReqDTO.getToAccount());

        return ldbService.getInquiry(reqDTO);
    }

    @PostMapping("payment")
    public ResultRes<?> payment(@Valid @RequestBody PaymentReqDTO paymentReqDTO) {
        return ldbService.getPayment(paymentReqDTO);
    }

    @PostMapping("report/userId")
    public ResultRes<?> reportUserId(@Valid @RequestBody ReportUserIdDTO reportUserIdDTO,
            @RequestParam(name = "page", defaultValue = "0", required = true) int page,
            @RequestParam(name = "size", defaultValue = "10", required = true) int size) {
        return ldbService.getReportByUserId(reportUserIdDTO.getUserId(), reportUserIdDTO.getVendor(),
                PageRequest.of(page, size));
    }

    @PostMapping("calculate")
    public ResultRes<?> calculate(@Valid @RequestBody CalculateFeeReq calculateFeeReq) {
        return ldbService.getCalculateFee(calculateFeeReq);
    }
}
