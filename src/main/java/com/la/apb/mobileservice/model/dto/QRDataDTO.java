package com.la.apb.mobileservice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 * Unified DTO for QR data response
 * Maps to common fields across TB_QR_MY_DYNAMIC, TB_QR_MY_STATIC, and
 * TB_QR_MERCHANT tables
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QRDataDTO {

    private Long id;
    private String ccy;
    private String accountName;
    private String accountNumber;
    private String aid;
    private BigDecimal amount;
    private String countryCode;
    private String city;
    private Object createAt; // Changed to Object to handle various date types from DB
    private String ccyCode;
    private String iin;
    private String member;
    private String paymentType;
    private String pfi;
    private String pim;
    private String purpose;
    private String qrCode;
    private String receiverId;
    private String status;
    private String username;
    private String qrType; // DYNAMIC, STATIC, MERCHANT

    /**
     * Create DTO from Map result of native query
     */
    public static QRDataDTO fromMap(java.util.Map<String, Object> map, String qrType) {
        if (map == null) {
            return null;
        }

        return QRDataDTO.builder()
                .id(map.get("id") != null ? ((Number) map.get("id")).longValue() : null)
                .ccy(getStringValue(map, "ccy"))
                .accountName(getStringValue(map, "accountName"))
                .accountNumber(getStringValue(map, "accountNumber"))
                .aid(getStringValue(map, "aid"))
                .amount(map.get("amount") != null ? new BigDecimal(map.get("amount").toString()) : BigDecimal.ZERO)
                .countryCode(getStringValue(map, "countryCode"))
                .city(getStringValue(map, "city"))
                .createAt(convertDate(map.get("createAt")))
                .ccyCode(getStringValue(map, "ccyCode"))
                .iin(getStringValue(map, "iin"))
                .member(getStringValue(map, "member"))
                .paymentType(getStringValue(map, "paymentType"))
                .pfi(getStringValue(map, "pfi"))
                .pim(getStringValue(map, "pim"))
                .purpose(getStringValue(map, "purpose"))
                .qrCode(getStringValue(map, "qrCode"))
                .receiverId(getStringValue(map, "receiverId"))
                .status(getStringValue(map, "status"))
                .username(getStringValue(map, "username"))
                .qrType(qrType)
                .build();
    }

    /**
     * Safely get String value from map
     */
    private static String getStringValue(java.util.Map<String, Object> map, String key) {
        Object value = map.get(key);
        return value != null ? value.toString() : null;
    }

    /**
     * Convert various date types to LocalDateTime or return as-is
     */
    private static Object convertDate(Object dateValue) {
        if (dateValue == null) {
            return null;
        }
        if (dateValue instanceof Timestamp) {
            return ((Timestamp) dateValue).toLocalDateTime();
        }
        if (dateValue instanceof java.sql.Date) {
            return ((java.sql.Date) dateValue).toLocalDate().atStartOfDay();
        }
        if (dateValue instanceof LocalDateTime) {
            return dateValue;
        }
        // Return as string if unknown type
        return dateValue.toString();
    }
}
