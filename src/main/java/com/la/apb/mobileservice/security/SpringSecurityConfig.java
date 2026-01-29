package com.la.apb.mobileservice.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.la.apb.mobileservice.security.exception.CustomAccessDeniedHandler;
import com.la.apb.mobileservice.security.exception.TokenExceptionEntryPoint;

@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true, securedEnabled = true, jsr250Enabled = true)
public class SpringSecurityConfig extends WebSecurityConfigurerAdapter {

    private final CustomAccessDeniedHandler customAccessDeniedHandler;
    private final TokenExceptionEntryPoint customTokenExceptionEntryPoint;

    @Autowired
    public SpringSecurityConfig(CustomAccessDeniedHandler customAccessDeniedHandler,
                                TokenExceptionEntryPoint customTokenExceptionEntryPoint) {

        this.customAccessDeniedHandler = customAccessDeniedHandler;
        this.customTokenExceptionEntryPoint = customTokenExceptionEntryPoint;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean("authenticationManager")
    @Override
    protected AuthenticationManager authenticationManager() throws Exception {
        return super.authenticationManager();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .csrf()
                .disable()
                .exceptionHandling()
                .accessDeniedHandler(customAccessDeniedHandler)
                .authenticationEntryPoint(customTokenExceptionEntryPoint)
                .and()
                .authorizeRequests()
                .anyRequest()
                .authenticated();
    }

}
