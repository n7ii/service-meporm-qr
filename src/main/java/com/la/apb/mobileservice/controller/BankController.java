package com.la.apb.mobileservice.controller;

import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.services.BankService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("")
@RequiredArgsConstructor
public class BankController {

    private final BankService bankService;

    @GetMapping("getbank")
    public ResultRes<?> getBank() {
        return bankService.getAllBank();
    }
}
