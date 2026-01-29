package com.la.apb.mobileservice.repository;

import com.la.apb.mobileservice.Entity.QRMyStatic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface QRMyStaticRepository extends JpaRepository<QRMyStatic, Long> {

    // ========== EXISTING QUERY (Single Record) ==========
    @Query(value = "select id,\n" +
            "       account_ccy as ccy,\n" +
            "       account_name as accountName,\n" +
            "       account_number as accountNumber,\n" +
            "       aid,\n" +
            "       0 as amount,\n" +
            "       country_code as countryCode,\n" +
            "       MERCHANT_CITY as city,\n" +
            "       create_at as createAt,\n" +
            "       currency as ccyCode,\n" +
            "       iin,\n" +
            "       member,\n" +
            "       payment_type as paymentType,\n" +
            "       pfi,\n" +
            "       pim,\n" +
            "       '' as purpose,\n" +
            "       qr_code as qrCode,\n" +
            "       receiver_id as receiverId,\n" +
            "       status,\n" +
            "       username\n" +
            "from MOBILE_BANKING_APP.TB_QR_MY_STATIC where RECEIVER_ID = :receiverId ", nativeQuery = true)
    Map<String, Object> findQRMyStatic(@Param("receiverId") String receiverId);

    // ========== NEW: SELECT ALL QUERIES ==========

    // Get ALL Static QR codes
    @Query(value = "select id,\n" +
            "       account_ccy as ccy,\n" +
            "       account_name as accountName,\n" +
            "       account_number as accountNumber,\n" +
            "       aid,\n" +
            "       0 as amount,\n" +
            "       country_code as countryCode,\n" +
            "       MERCHANT_CITY as city,\n" +
            "       create_at as createAt,\n" +
            "       currency as ccyCode,\n" +
            "       iin,\n" +
            "       member,\n" +
            "       payment_type as paymentType,\n" +
            "       pfi,\n" +
            "       pim,\n" +
            "       '' as purpose,\n" +
            "       qr_code as qrCode,\n" +
            "       receiver_id as receiverId,\n" +
            "       status,\n" +
            "       username\n" +
            "from MOBILE_BANKING_APP.TB_QR_MY_STATIC", nativeQuery = true)
    List<Map<String, Object>> findAllStaticQR();

    // Count all records
    @Query(value = "SELECT COUNT(*) FROM MOBILE_BANKING_APP.TB_QR_MY_STATIC", nativeQuery = true)
    Long countAllStaticQR();
}
