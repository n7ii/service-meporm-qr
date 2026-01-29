package com.la.apb.mobileservice.security.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.common.exceptions.InvalidTokenException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.la.apb.mobileservice.model.default_res.HeaderRes;
import com.la.apb.mobileservice.model.default_res.InitializeRes;
import com.la.apb.mobileservice.model.default_res.ResultRes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Slf4j
@Component
public class TokenExceptionEntryPoint implements AuthenticationEntryPoint {
    private final InitializeRes initializeRes;

    public TokenExceptionEntryPoint(InitializeRes initializeRes) {
        this.initializeRes = initializeRes;
    }

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) {
        Throwable cause = authException.getCause();
        response.setStatus(HttpStatus.OK.value());
        response.setHeader("Content-Type", "application/json;charset=UTF-8");
        try {
            if (cause instanceof InvalidTokenException) {
                log.info("|=-> Authentication entry point Invalid Token 401");
                final HeaderRes header = initializeRes.initializeError04("E401", authException.getMessage());
                final ResultRes<Object> result = new ResultRes<>(header, null);
                response.getWriter().write(result.toString());
            } else {
                log.info("|=-> Authentication entry point Unauthorized 401");
                final HeaderRes header = initializeRes.initializeError04("E401", authException.getMessage());
                final ResultRes<Object> result = new ResultRes<>(header, null);
                response.getWriter().write(result.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
