package com.la.apb.mobileservice.model.custom_req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Size;

@Data
public class InquiryReqDTO {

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
    @Size(min = 12, max = 20, message = "toAccount must be between 12 to 20 characters")
    private String toAccount;

    @Schema(example = "400100", required = true)
    @Size(min = 5, max = 10, message = "branchId must be between 5 to 10 characters")
    private String branchId;

    @Schema(example = "00100900", required = true)
    @Size(min = 5, max = 10, message = "tellerId must be between 5 to 10 characters")
    private String tellerId;

    @Schema(example = "MEPM", required = true)
    @Size(min = 2, max = 10, message = "channel must be between 2 to 10 characters")
    private String channel;

    @Schema(example = "")
    private String senderPhotoPath;

    @Schema(example = "DD")
    @Size(min = 2, max = 10, message = "channel must be between 2 to 10 characters")
    private String senderMethod;

}
