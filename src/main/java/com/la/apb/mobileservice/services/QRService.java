package com.la.apb.mobileservice.services;

import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.model.dto.QRDataDTO;

import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

/**
 * Service interface for QR data operations across split database tables
 */
public interface QRService {

    /**
     * Find QR data from TB_QR_MY_DYNAMIC table
     * 
     * @param receiverId the receiver ID to search
     * @return Map containing QR data fields
     */
    Map<String, Object> findQRMyDynamic(String receiverId);

    /**
     * Find QR data from TB_QR_MY_STATIC table
     * 
     * @param receiverId the receiver ID to search
     * @return Map containing QR data fields
     */
    Map<String, Object> findQRMyStatic(String receiverId);

    /**
     * Find QR data from TB_QR_MERCHANT table
     * 
     * @param receiverId the receiver ID to search
     * @return Map containing QR data fields
     */
    Map<String, Object> findQRMerchant(String receiverId);

    /**
     * Find QR data from any table by receiver ID
     * Searches in order: DYNAMIC -> STATIC -> MERCHANT
     * 
     * @param receiverId the receiver ID to search
     * @return QRDataDTO with unified response
     */
    QRDataDTO findQRByReceiverId(String receiverId);

    /**
     * Check if user exists in TB_APP_CUSTOMER
     * 
     * @param userName the username to check
     * @return true if exists, false otherwise
     */
    boolean existsCustomerByUsername(String userName);

    /**
     * Get all customers from TB_APP_CUSTOMER
     *
     * @return List of AppCustomer
     */
    ResultRes<?> findAllCustomers(Pageable pageable);

    // /**
    // * Get all customers response with HTTP status
    // *
    // * @return ResponseEntity with all customers or error
    // */
    //// ResponseEntity<?> getAllCustomersResponse();

    /**
     * Get QR data response
     * 
     * @param receiverId the receiver ID to search
     * @return ResultRes with QR data or error
     */
    ResultRes<?> getQRDataResponse(String receiverId);

    /**
     * Get QR Dynamic data response
     * 
     * @param receiverId the receiver ID to search
     * @return ResultRes with QR data or error
     */
    ResultRes<?> getQRMyDynamicResponse(String receiverId);

    /**
     * Get QR Static data response
     * 
     * @param receiverId the receiver ID to search
     * @return ResultRes with QR data or error
     */
    ResultRes<?> getQRMyStaticResponse(String receiverId);

    /**
     * Get QR Merchant data response
     * 
     * @param receiverId the receiver ID to search
     * @return ResultRes with QR data or error
     */
    ResultRes<?> getQRMerchantResponse(String receiverId);

    // ========== NEW METHODS FOR SELECT ALL ==========

    /**
     * Get all Dynamic QR codes
     * 
     * @return List of QRDataDTO
     */
    List<QRDataDTO> findAllDynamicQR();

    /**
     * Get all Static QR codes
     * 
     * @return List of QRDataDTO
     */
    List<QRDataDTO> findAllStaticQR();

    /**
     * Get all Merchant QR codes
     * 
     * @return List of QRDataDTO
     */
    List<QRDataDTO> findAllMerchantQR();

    /**
     * Get all QR codes from all tables
     * 
     * @return List of QRDataDTO
     */
    List<QRDataDTO> findAllQRCodes();

    /**
     * Get Dynamic QR codes with pagination
     * 
     * @param page page number (0-indexed)
     * @param size page size
     * @return List of QRDataDTO
     */
    List<QRDataDTO> findAllDynamicQRWithPagination(int page, int size);

    /**
     * Get Dynamic QR codes by status
     * 
     * @param status status to filter
     * @return List of QRDataDTO
     */
    List<QRDataDTO> findAllDynamicQRByStatus(String status);

    /**
     * Get count of QR codes in all tables
     * 
     * @return Map with counts for each table type
     */
    Map<String, Long> getQRCodeCounts();

    // Response methods for new SELECT ALL endpoints
    ResultRes<?> getAllDynamicQRResponse();

    ResultRes<?> getAllStaticQRResponse();

    ResultRes<?> getAllMerchantQRResponse();

    ResultRes<?> getAllQRCodesResponse();

    ResultRes<?> getAllDynamicQRWithPaginationResponse(int page, int size);

    ResultRes<?> getAllDynamicQRByStatusResponse(String status);

    ResultRes<?> getQRCodeCountsResponse();

    // ========== CUSTOMER PROFILE METHODS ==========

    /**
     * Find customer profile with document details by customer ID
     * 
     * @param customerId the customer ID to search
     * @param langCode   the language code for document type name (default: 'lo')
     * @return Map containing customer profile data fields
     */
    Map<String, Object> findCustomerProfile(Long customerId, String langCode);

    /**
     * Get customer profile response
     * 
     * @param customerId the customer ID to search
     * @param langCode   the language code for document type name
     * @return ResultRes with customer profile data or error
     */
    ResultRes<?> getCustomerProfileResponse(Long customerId, String langCode);

    /**
     * Find all customer profiles with document details
     * 
     * @param langCode the language code for document type name (default: 'lo')
     * @return List of Maps containing customer profile data fields
     */
    List<Map<String, Object>> findAllCustomerProfiles(String langCode);

    /**
     * Get all customer profiles response
     * 
     * @param langCode the language code for document type name
     * @return ResultRes with all customer profiles data or error
     */
    ResultRes<?> getAllCustomerProfilesResponse(String langCode);

}
