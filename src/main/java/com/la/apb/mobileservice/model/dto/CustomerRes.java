package com.la.apb.mobileservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerRes {
    private Integer customerId;
    private String tel;
    private String status;
    private String message;
}
