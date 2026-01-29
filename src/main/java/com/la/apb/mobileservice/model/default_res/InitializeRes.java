package com.la.apb.mobileservice.model.default_res;

import brave.Tracer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class InitializeRes {
    private final Tracer tracer;

    public InitializeRes(Tracer tracer) {
        this.tracer = tracer;
    }

    public String getTracer() {
        return tracer.currentSpan().context().traceIdString();
    }

    //Status should hold normal
    public HeaderRes initializeIsSuccess01(String code, String message) {
        return new HeaderRes(code, message, StatusTrans.SUCCESS.getValue(), getTracer());
    }

    //Status should hold checking
    public HeaderRes initializeHold02(String code, String message) {
        return new HeaderRes(code, message, StatusTrans.HOLD.getValue(), getTracer());
    }

    //Status should revert now
    public HeaderRes initializeRevert03(String code, String message) {
        return new HeaderRes(code, message, StatusTrans.REFUND.getValue(), getTracer());
    }

    //Status should revert now
    public HeaderRes initializeError04(String code, String message) {
        return new HeaderRes(code, message, StatusTrans.ERROR.getValue(), getTracer());
    }

    //Status should hold normal
    public HeaderRes initializeNormal01WithReceiveCode(String code, String receiveCode, String message) {
        return new HeaderRes(code, handleCodeAndMessage(receiveCode, message), StatusTrans.SUCCESS.getValue(), getTracer());
    }

    //Status should hold checking
    public HeaderRes initializeHold02WithReceiveCode(String code, String receiveCode, String message) {
        return new HeaderRes(code, handleCodeAndMessage(receiveCode, message), StatusTrans.HOLD.getValue(), getTracer());
    }

    //Status should revert now
    public HeaderRes initializeRevert03WithReceiveCode(String code, String receiveCode, String message) {
        return new HeaderRes(code, handleCodeAndMessage(receiveCode, message), StatusTrans.REFUND.getValue(), getTracer());
    }

    public HeaderRes initializeError04WithReceiveCode(String code, String receiveCode, String message) {
        return new HeaderRes(code, handleCodeAndMessage(receiveCode, message), StatusTrans.ERROR.getValue(), getTracer());
    }

    public String handleCodeAndMessage(String code, String msg) {
        return "[" + code + "]" + msg;
    }
}
