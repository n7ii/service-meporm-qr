package com.la.apb.mobileservice.model.custom_req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Size;

@Data
public class ReportUserIdDTO {
    @Schema(example = "4417832", required = true)
    @Size(min = 1, max = 50, message = "userId must be between 1 to 50 characters")
    private String userId;

    @Schema(example = "ALL", required = true)
    @Size(min = 2, max = 20, message = "vendor must be between 2 to 20 characters")
    private String vendor;
}
