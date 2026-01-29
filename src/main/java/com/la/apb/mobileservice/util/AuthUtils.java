package com.la.apb.mobileservice.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@Component
public class AuthUtils {

    public String getAuthName() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        log.info("Auth Name: " + auth.getName());
        return auth.getName();
    }

    public void getHttpServletReq(HttpServletRequest httpServletRequest) {
        log.info("Auth Name: " + httpServletRequest.getContextPath());
    }
}
