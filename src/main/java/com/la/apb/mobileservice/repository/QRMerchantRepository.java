package com.la.apb.mobileservice.repository;

import com.la.apb.mobileservice.Entity.QRMerchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface QRMerchantRepository extends JpaRepository<QRMerchant, Long> {

    // ========== EXISTING QUERY (Single Record) ==========
    @Query(value = "select id,\n" +
            "       transaction_currency_53 as ccy,\n" +
            "       merchant_name_59 as accountName,\n" +
            "       account_number as accountNumber,\n" +
            "       aid_38_00 as aid,\n" +
            "       0 as amount,\n" +
            "       country_code_58 as countryCode,\n" +
            "       merchant_city_90 as city,\n" +
            "       create_at as createAt,\n" +
            "       CCY_CODE as ccyCode,\n" +
            "       iin_38_01 as iin,\n" +
            "       IIN_NAME as member,\n" +
            "       payment_type_38_02 as paymentType,\n" +
            "       PAYLOAD_FORMAT_INDICATOR_00 as pfi,\n" +
            "       POINT_OF_INITIATION_METHOD_01 as pim,\n" +
            "       '' as purpose,\n" +
            "       qr_code as qrCode,\n" +
            "       receiver_id_38_03 as receiverId,\n" +
            "       status_qr as status,\n" +
            "       username\n" +
            "from MOBILE_BANKING_APP.TB_QR_MERCHANT where RECEIVER_ID_38_03 = :receiverId ", nativeQuery = true)
    Map<String, Object> findQRMerchant(@Param("receiverId") String receiverId);

    // ========== NEW: SELECT ALL QUERIES ==========

    // Get ALL Merchant QR codes
    @Query(value = "select id,\n" +
            "       transaction_currency_53 as ccy,\n" +
            "       merchant_name_59 as accountName,\n" +
            "       account_number as accountNumber,\n" +
            "       aid_38_00 as aid,\n" +
            "       0 as amount,\n" +
            "       country_code_58 as countryCode,\n" +
            "       merchant_city_90 as city,\n" +
            "       create_at as createAt,\n" +
            "       CCY_CODE as ccyCode,\n" +
            "       iin_38_01 as iin,\n" +
            "       IIN_NAME as member,\n" +
            "       payment_type_38_02 as paymentType,\n" +
            "       PAYLOAD_FORMAT_INDICATOR_00 as pfi,\n" +
            "       POINT_OF_INITIATION_METHOD_01 as pim,\n" +
            "       '' as purpose,\n" +
            "       qr_code as qrCode,\n" +
            "       receiver_id_38_03 as receiverId,\n" +
            "       status_qr as status,\n" +
            "       username\n" +
            "from MOBILE_BANKING_APP.TB_QR_MERCHANT", nativeQuery = true)
    List<Map<String, Object>> findAllMerchantQR();

    // Count all records
    @Query(value = "SELECT COUNT(*) FROM MOBILE_BANKING_APP.TB_QR_MERCHANT", nativeQuery = true)
    Long countAllMerchantQR();
}
