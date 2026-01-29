package com.la.apb.mobileservice.model.custom_req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

@Data
public class CalculateFeeReq {
    @Schema(example = "ABCDEFGHIJKLMN", required = true)
    @Size(min = 1, max = 100, message = "senderName must be between 1 to 100 characters")
    private String referenceId;

    @Schema(example = "100000", required = true)
    @DecimalMin(value = "0.01", message = "amount must be at least 0.01")
    @DecimalMax(value = "100000000000", message = "amount must not exceed 100,000,000,000")
    private BigDecimal amount;


    @Schema(example = "LAK", required = true)
    @Size(min = 1, max = 20, message = "ccy must be between 1 to 20 characters")
    private String ccy;
}
