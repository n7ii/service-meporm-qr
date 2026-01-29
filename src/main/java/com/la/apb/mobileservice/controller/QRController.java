package com.la.apb.mobileservice.controller;

import com.la.apb.mobileservice.model.default_res.HeaderRes;
import com.la.apb.mobileservice.model.default_res.InitializeRes;
import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.services.QRService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for QR data operations
 */
@RestController
@RequestMapping("")
@RequiredArgsConstructor
@Slf4j
@Api(tags = "QR Data Controller", description = "APIs for managing QR data across split databases")
public class QRController {

    private final QRService qrService;
    private final InitializeRes initializeRes;

    // ========== EXISTING ENDPOINTS (Single Record) ==========

    @GetMapping("/dynamic/{receiverId}")
    @ApiOperation(value = "Get QR Dynamic data", notes = "Retrieves QR data from TB_QR_MY_DYNAMIC table")
    public ResultRes<?> getQRMyDynamic(
            @ApiParam(value = "Receiver ID", required = true) @PathVariable String receiverId) {
        log.info("GET /api/v1/qr/dynamic/{}", receiverId);
        return qrService.getQRMyDynamicResponse(receiverId);
    }

    @GetMapping("/static/{receiverId}")
    @ApiOperation(value = "Get QR Static data", notes = "Retrieves QR data from TB_QR_MY_STATIC table")
    public ResultRes<?> getQRMyStatic(
            @ApiParam(value = "Receiver ID", required = true) @PathVariable String receiverId) {
        log.info("GET /api/v1/qr/static/{}", receiverId);
        return qrService.getQRMyStaticResponse(receiverId);
    }

    @GetMapping("/merchant/{receiverId}")
    @ApiOperation(value = "Get QR Merchant data", notes = "Retrieves QR data from TB_QR_MERCHANT table")
    public ResultRes<?> getQRMerchant(
            @ApiParam(value = "Receiver ID", required = true) @PathVariable String receiverId) {
        log.info("GET /api/v1/qr/merchant/{}", receiverId);
        return qrService.getQRMerchantResponse(receiverId);
    }

    @GetMapping("/search/{receiverId}")
    @ApiOperation(value = "Search QR data across all tables", notes = "Searches QR data in order: DYNAMIC -> STATIC -> MERCHANT")
    public ResultRes<?> searchQRData(
            @ApiParam(value = "Receiver ID", required = true) @PathVariable String receiverId) {
        log.info("GET /api/v1/qr/search/{}", receiverId);
        return qrService.getQRDataResponse(receiverId);
    }

    @GetMapping("/customer/exists")
    @ApiOperation(value = "Check if customer exists", notes = "Checks if username exists in TB_APP_CUSTOMER")
    public ResultRes<?> checkCustomerExists(
            @ApiParam(value = "Username to check", required = true) @RequestParam String userName) {
        log.info("GET /api/v1/qr/customer/exists?userName={}", userName);
        boolean exists = qrService.existsCustomerByUsername(userName);

        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("exists", exists);
        data.put("userName", userName);

        final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
        return new ResultRes<>(header, data);
    }

//    @GetMapping("/customer/all")
//    @ApiOperation(value = "Get all customers", notes = "Retrieves all customer data from TB_APP_CUSTOMER")
//    public ResultRes<?> findCustomerAll(@RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size) {
//        log.info("GET /api/v1/qr/customer/all");
//        return qrService.findAllCustomers(PageRequest.of(page, size));
//    }

    // ========== NEW ENDPOINTS FOR SELECT ALL ==========

    /**
     * Get ALL Dynamic QR codes
     * GET /api/v1/qr/dynamic/all
     */
    @GetMapping("/dynamic/all")
    @ApiOperation(value = "Get all Dynamic QR codes", notes = "Retrieves all QR data from TB_QR_MY_DYNAMIC table")
    public ResultRes<?> getAllDynamicQR() {
        log.info("GET /api/v1/qr/dynamic/all");
        return qrService.getAllDynamicQRResponse();
    }

    /**
     * Get ALL Static QR codes
     * GET /api/v1/qr/static/all
     */
    @GetMapping("/static/all")
    @ApiOperation(value = "Get all Static QR codes", notes = "Retrieves all QR data from TB_QR_MY_STATIC table")
    public ResultRes<?> getAllStaticQR() {
        log.info("GET /api/v1/qr/static/all");
        return qrService.getAllStaticQRResponse();
    }

    /**
     * Get ALL Merchant QR codes
     * GET /api/v1/qr/merchant/all
     */
    @GetMapping("/merchant/all")
    @ApiOperation(value = "Get all Merchant QR codes", notes = "Retrieves all QR data from TB_QR_MERCHANT table")
    public ResultRes<?> getAllMerchantQR() {
        log.info("GET /api/v1/qr/merchant/all");
        return qrService.getAllMerchantQRResponse();
    }

    /**
     * Get ALL QR codes from all tables
     * GET /api/v1/qr/all
     */
    @GetMapping("/all")
    @ApiOperation(value = "Get all QR codes", notes = "Retrieves all QR data from all tables (DYNAMIC, STATIC, MERCHANT)")
    public ResultRes<?> getAllQRCodes() {
        log.info("GET /api/v1/qr/all");
        return qrService.getAllQRCodesResponse();
    }

    /**
     * Get Dynamic QR codes with pagination
     * GET /api/v1/qr/dynamic/all/paginated?page=0&size=10
     */
    @GetMapping("/dynamic/all/paginated")
    @ApiOperation(value = "Get Dynamic QR codes with pagination", notes = "Retrieves paginated QR data from TB_QR_MY_DYNAMIC table")
    public ResultRes<?> getAllDynamicQRPaginated(
            @ApiParam(value = "Page number (0-indexed)", defaultValue = "0") @RequestParam(defaultValue = "0") int page,
            @ApiParam(value = "Page size", defaultValue = "10") @RequestParam(defaultValue = "10") int size) {
        log.info("GET /api/v1/qr/dynamic/all/paginated?page={}&size={}", page, size);
        return qrService.getAllDynamicQRWithPaginationResponse(page, size);
    }

    /**
     * Get Dynamic QR codes by status
     * GET /api/v1/qr/dynamic/status/{status}
     */
    @GetMapping("/dynamic/status/{status}")
    @ApiOperation(value = "Get Dynamic QR codes by status", notes = "Retrieves QR data filtered by status from TB_QR_MY_DYNAMIC table")
    public ResultRes<?> getAllDynamicQRByStatus(
            @ApiParam(value = "Status to filter", required = true) @PathVariable String status) {
        log.info("GET /api/v1/qr/dynamic/status/{}", status);
        return qrService.getAllDynamicQRByStatusResponse(status);
    }

    /**
     * Get count of QR codes in all tables
     * GET /api/v1/qr/counts
     */
    @GetMapping("/counts")
    @ApiOperation(value = "Get QR code counts", notes = "Returns count of QR codes in each table (DYNAMIC, STATIC, MERCHANT)")
    public ResultRes<?> getQRCodeCounts() {
        log.info("GET /api/v1/qr/counts");
        return qrService.getQRCodeCountsResponse();
    }

    // ========== CUSTOMER PROFILE ENDPOINTS ==========

    /**
     * Get customer profile with document details
     * GET /api/v1/qr/customer/profile/{customerId}
     */
    @GetMapping("/customer/profile/{customerId}")
    @ApiOperation(value = "Get customer profile", notes = "Retrieves customer profile with document details from TB_APP_CUSTOMER, TB_APP_CUSTOMER_PROFILE, and TB_APP_REFERENCE_DOC_TYPE_DETAIL tables")
    public ResultRes<?> getCustomerProfile(
            @ApiParam(value = "Customer ID", required = true) @PathVariable Long customerId,
            @ApiParam(value = "Language code for document type name", defaultValue = "lo") @RequestParam(defaultValue = "lo") String langCode) {
        log.info("GET /api/v1/qr/customer/profile/{} with langCode={}", customerId, langCode);
        return qrService.getCustomerProfileResponse(customerId, langCode);
    }

    /**
     * Get all customer profiles with document details
     * GET /api/v1/qr/customer/profile/all
     */
    @GetMapping("/customer/profile/all")
    @ApiOperation(value = "Get all customer profiles", notes = "Retrieves all customer profiles with document details from TB_APP_CUSTOMER, TB_APP_CUSTOMER_PROFILE, and TB_APP_REFERENCE_DOC_TYPE_DETAIL tables")
    public ResultRes<?> getAllCustomerProfiles(
            @ApiParam(value = "Language code for document type name", defaultValue = "lo") @RequestParam(defaultValue = "lo") String langCode) {
        log.info("GET /api/v1/qr/customer/profile/all with langCode={}", langCode);
        return qrService.getAllCustomerProfilesResponse(langCode);
    }
}
