package com.la.apb.mobileservice.model.custom_req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Size;

@Data
public class InquiryReqNewDTO {
    @Schema(example = "4417832", required = true)
    @Size(min = 5, max = 20, message = "senderUser must be between 5 to 20 characters")
    private String senderUser;

    @Schema(example = "0000100110009823", required = true)
    @Size(min = 12, max = 20, message = "senderAccount must be between 12 to 20 characters")
    private String senderAccount;

    @Schema(example = "Mr.Tar", required = true)
    @Size(min = 1, max = 50, message = "senderName must be between 1 to 50 characters")
    private String senderName;

    @Schema(example = "THB", required = true)
    @Size(min = 1, max = 5, message = "senderCcy must be between 1 to 5 characters")
    private String senderCcy;

    @Schema(example = "0302002410007515", required = true)
    @Size(min = 15, max = 20, message = "toAccount must be between 15 to 20 characters")
    private String toAccount;

    @Schema(example = "MEPM", required = true)
    @Size(min = 2, max = 10, message = "channel must be between 2 to 10 characters")
    private String channel;

    @Schema(example = "NULL")
    private String senderPhotoPath;
}
