package com.la.apb.mobileservice.exceptions;

import brave.Tracer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.la.apb.mobileservice.model.default_res.HeaderRes;
import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.model.default_res.StatusTrans;

@Slf4j
@Component
public class InitializeResponseEx {
    private final Tracer tracer;

    @Autowired
    public InitializeResponseEx(Tracer tracer) {
        this.tracer = tracer;
    }

    public ResultRes<?> errorMessageCustom(String code, String message) {
        ResultRes<?> res = new ResultRes<>();
        res.setBody(null);
        res.setHeader(new HeaderRes(code, message, StatusTrans.ERROR.getValue(), tracer.currentSpan().context().traceIdString()));
        return res;
    }
}
