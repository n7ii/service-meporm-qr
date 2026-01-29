package com.la.apb.mobileservice.security.exception;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.util.HtmlUtils;

import java.io.IOException;
import java.util.Map;

@Slf4j
public class UserOAuth2ExceptionSerializer extends StdSerializer<UserOAuth2Exception> {
    protected UserOAuth2ExceptionSerializer() {
        super(UserOAuth2Exception.class);
    }

    @Override
    public void serialize(UserOAuth2Exception e, JsonGenerator generator, SerializerProvider serializerProvider) throws IOException {
        generator.writeStartObject();
        generator.writeStringField("timestamp", "");
        generator.writeObjectField("code", e.getHttpErrorCode());
        String message = e.getMessage();
        if (message != null) {
            message = HtmlUtils.htmlEscape(message);
        }

        if (e.getAdditionalInformation() != null) {
            for (Map.Entry<String, String> entry : e.getAdditionalInformation().entrySet()) {
                String key = entry.getKey();
                String add = entry.getValue();
                generator.writeStringField(key, add);
            }
        }

        generator.writeStringField("message", e.getCause().getMessage());
        generator.writeStringField("statusRefund", String.valueOf(false));
        generator.writeStringField("data", null);
        generator.writeEndObject();
        log.info("|=-> Oauth 2 Exception status " + e.getHttpErrorCode() + " | " + e.getCause().getMessage());
    }
}
