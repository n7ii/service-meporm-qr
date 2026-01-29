package com.la.apb.mobileservice.model.default_res;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;



@Data
@JsonPropertyOrder({
        "header",
        "body",
})
@EqualsAndHashCode(callSuper = false)
public class ResultRes<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @JsonProperty("header")
    private HeaderRes header;


    @JsonProperty("body")
    private T body;

    public ResultRes() {
    }

    public ResultRes(HeaderRes header, T body) {
        this.header = header;
        this.body = body;
    }

    @Override
    public String toString() {
        ObjectMapper mapper = new ObjectMapper();

        String jsonString = "";
        try {
            mapper.enable(SerializationFeature.INDENT_OUTPUT);
            jsonString = mapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return jsonString;
    }
}
