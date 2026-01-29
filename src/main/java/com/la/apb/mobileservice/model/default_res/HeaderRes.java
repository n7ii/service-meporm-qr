package com.la.apb.mobileservice.model.default_res;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


@Data
@NoArgsConstructor
@JsonPropertyOrder({
        "timestamp",
        "code",
        "message",
        "status",
        "traceId",
})
public class HeaderRes implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @JsonProperty("timestamp")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MM-dd-yyyy hh:mm:ss", timezone = "Asia/Vientiane")
    private Date timestamp;

    @JsonProperty("code")
    private String code;

    @JsonProperty("message")
    private String message;

    @JsonProperty("status")
    private String status;

    @JsonProperty("traceId")
    private String traceId;

    public HeaderRes(String code, String message, String status, String traceId) {
        this.timestamp = new Date();
        this.code = code;
        this.message = message;
        this.status = status;
        this.traceId = traceId;
    }

}
