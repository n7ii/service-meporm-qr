package com.la.apb.mobileservice.model.custom_dto;

import lombok.Data;

@Data
public class CheckTokenDTO {
    private String token;
    private String scope;
    private String jti;
    private int expireIn;
    private boolean success;
}
