package com.la.apb.mobileservice.repository;

import com.la.apb.mobileservice.Entity.QRMyDynamic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface QRMyDynamicRepository extends JpaRepository<QRMyDynamic, Long> {

    // ========== EXISTING QUERY (Single Record) ==========
    @Query(value = "select id,\n" +
            "       account_ccy as ccy,\n" +
            "       account_name as accountName,\n" +
            "       account_number as accountNumber,\n" +
            "       aid,\n" +
            "       amount,\n" +
            "       country_code as countryCode,\n" +
            "       MERCHANT_CITY as city,\n" +
            "       create_at as createAt,\n" +
            "       currency as ccyCode,\n" +
            "       iin,\n" +
            "       member,\n" +
            "       payment_type as paymentType,\n" +
            "       pfi,\n" +
            "       pim,\n" +
            "       purpose,\n" +
            "       qr_code as qrCode,\n" +
            "       receiver_id as receiverId,\n" +
            "       status,\n" +
            "       username\n" +
            "from MOBILE_BANKING_APP.TB_QR_MY_DYNAMIC where RECEIVER_ID = :receiverId ", nativeQuery = true)
    Map<String, Object> findQRMyDynamic(@Param("receiverId") String receiverId);

    // ========== NEW: SELECT ALL QUERIES ==========

    // Get ALL Dynamic QR codes
    @Query(value = "select id,\n" +
            "       account_ccy as ccy,\n" +
            "       account_name as accountName,\n" +
            "       account_number as accountNumber,\n" +
            "       aid,\n" +
            "       amount,\n" +
            "       country_code as countryCode,\n" +
            "       MERCHANT_CITY as city,\n" +
            "       create_at as createAt,\n" +
            "       currency as ccyCode,\n" +
            "       iin,\n" +
            "       member,\n" +
            "       payment_type as paymentType,\n" +
            "       pfi,\n" +
            "       pim,\n" +
            "       purpose,\n" +
            "       qr_code as qrCode,\n" +
            "       receiver_id as receiverId,\n" +
            "       status,\n" +
            "       username\n" +
            "from MOBILE_BANKING_APP.TB_QR_MY_DYNAMIC", nativeQuery = true)
    List<Map<String, Object>> findAllDynamicQR();

    // Get ALL Dynamic QR codes with pagination
    @Query(value = "select id,\n" +
            "       account_ccy as ccy,\n" +
            "       account_name as accountName,\n" +
            "       account_number as accountNumber,\n" +
            "       aid,\n" +
            "       amount,\n" +
            "       country_code as countryCode,\n" +
            "       MERCHANT_CITY as city,\n" +
            "       create_at as createAt,\n" +
            "       currency as ccyCode,\n" +
            "       iin,\n" +
            "       member,\n" +
            "       payment_type as paymentType,\n" +
            "       pfi,\n" +
            "       pim,\n" +
            "       purpose,\n" +
            "       qr_code as qrCode,\n" +
            "       receiver_id as receiverId,\n" +
            "       status,\n" +
            "       username\n" +
            "from MOBILE_BANKING_APP.TB_QR_MY_DYNAMIC " +
            "ORDER BY create_at DESC " +
            "OFFSET :offset ROWS FETCH NEXT :limit ROWS ONLY", nativeQuery = true)
    List<Map<String, Object>> findAllDynamicQRWithPagination(
            @Param("offset") int offset,
            @Param("limit") int limit);

    // Get ALL Dynamic QR codes by Status
    @Query(value = "select id,\n" +
            "       account_ccy as ccy,\n" +
            "       account_name as accountName,\n" +
            "       account_number as accountNumber,\n" +
            "       aid,\n" +
            "       amount,\n" +
            "       country_code as countryCode,\n" +
            "       MERCHANT_CITY as city,\n" +
            "       create_at as createAt,\n" +
            "       currency as ccyCode,\n" +
            "       iin,\n" +
            "       member,\n" +
            "       payment_type as paymentType,\n" +
            "       pfi,\n" +
            "       pim,\n" +
            "       purpose,\n" +
            "       qr_code as qrCode,\n" +
            "       receiver_id as receiverId,\n" +
            "       status,\n" +
            "       username\n" +
            "from MOBILE_BANKING_APP.TB_QR_MY_DYNAMIC where status = :status", nativeQuery = true)
    List<Map<String, Object>> findAllDynamicQRByStatus(@Param("status") String status);

    // Count all records
    @Query(value = "SELECT COUNT(*) FROM MOBILE_BANKING_APP.TB_QR_MY_DYNAMIC", nativeQuery = true)
    Long countAllDynamicQR();
}
