package com.la.apb.mobileservice.security.exception;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import com.la.apb.mobileservice.model.default_res.HeaderRes;
import com.la.apb.mobileservice.model.default_res.InitializeRes;
import com.la.apb.mobileservice.model.default_res.ResultRes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Slf4j
@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {
    private final InitializeRes initializeRes;

    public CustomAccessDeniedHandler(InitializeRes initializeRes) {
        this.initializeRes = initializeRes;
    }

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException au) {
        response.setStatus(HttpStatus.OK.value());
        response.setHeader("Content-Type", "application/json;charset=UTF-8");
        try {
            log.info("|=-> Access denied handler");
            final HeaderRes header = initializeRes.initializeError04("E400", au.getMessage());
            final ResultRes<Object> result = new ResultRes<>(header, null);
            response.getWriter().write(result.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
