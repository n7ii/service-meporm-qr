package com.la.apb.mobileservice.model.custom_req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

@Data
public class PaymentReqDTO {

    @Schema(example = "ABCDEFGHIJKLMN", required = true)
    @Size(min = 10, max = 50, message = "referenceId must be between 1 to 50 characters")
    private String referenceId;

    @Schema(example = "1000", required = true)
    @DecimalMin(value = "0.01", message = "amount must be at least 0.01")
    @DecimalMax(value = "100000000000", message = "amount must not exceed 100,000,000,000")
    private BigDecimal amount;

    @Schema(example = "0", required = true)
    @DecimalMin(value = "0", message = "fee must be at least 0")
    @DecimalMax(value = "100000000000", message = "fee must not exceed 100,000,000,000")
    private BigDecimal fee;

    @Schema(example = "Drink Beer", required = true)
    private String purpose;

    @Schema(example = "")
    private String senderPhotoPath;

}
