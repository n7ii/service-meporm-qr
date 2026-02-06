package com.la.apb.mobileservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerReq {
    @NotNull(message = "Customer ID is required")
    private Integer customerId;

    @NotNull(message = "Phone number is required")
    private String tel;
}
