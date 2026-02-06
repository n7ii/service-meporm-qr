package com.la.apb.mobileservice.services.Impl;

import com.la.apb.mobileservice.Entity.AppCustomer;
import com.la.apb.mobileservice.model.default_res.HeaderRes;
import com.la.apb.mobileservice.model.default_res.InitializeRes;
import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.model.dto.QRDataDTO;
import com.la.apb.mobileservice.repository.AppCustomerRepository;
import com.la.apb.mobileservice.repository.CustomerProfileRepository;
import com.la.apb.mobileservice.repository.QRMerchantRepository;
import com.la.apb.mobileservice.repository.QRMyDynamicRepository;
import com.la.apb.mobileservice.repository.QRMyStaticRepository;
import com.la.apb.mobileservice.services.QRService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Implementation of QRService for handling split database QR queries
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class QRServiceImpl implements QRService {

    private final QRMyDynamicRepository qrMyDynamicRepository;
    private final QRMyStaticRepository qrMyStaticRepository;
    private final QRMerchantRepository qrMerchantRepository;
    private final AppCustomerRepository appCustomerRepository;
    private final CustomerProfileRepository customerProfileRepository;
    private final InitializeRes initializeRes;

    @Override
    public Map<String, Object> findQRMyDynamic(String receiverId) {
        log.debug("Finding QR Dynamic for receiverId: {}", receiverId);
        return qrMyDynamicRepository.findQRMyDynamic(receiverId);
    }

    @Override
    public Map<String, Object> findQRMyStatic(String receiverId) {
        log.debug("Finding QR Static for receiverId: {}", receiverId);
        return qrMyStaticRepository.findQRMyStatic(receiverId);
    }

    @Override
    public Map<String, Object> findQRMerchant(String receiverId) {
        log.debug("Finding QR Merchant for receiverId: {}", receiverId);
        return qrMerchantRepository.findQRMerchant(receiverId);
    }

    @Override
    public QRDataDTO findQRByReceiverId(String receiverId) {
        log.debug("Searching QR data across all tables for receiverId: {}", receiverId);

        // Try Dynamic first
        Map<String, Object> dynamicResult = findQRMyDynamic(receiverId);
        if (dynamicResult != null && !dynamicResult.isEmpty()) {
            log.debug("Found QR data in DYNAMIC table");
            return QRDataDTO.fromMap(dynamicResult, "DYNAMIC");
        }

        // Try Static
        Map<String, Object> staticResult = findQRMyStatic(receiverId);
        if (staticResult != null && !staticResult.isEmpty()) {
            log.debug("Found QR data in STATIC table");
            return QRDataDTO.fromMap(staticResult, "STATIC");
        }

        // Try Merchant
        Map<String, Object> merchantResult = findQRMerchant(receiverId);
        if (merchantResult != null && !merchantResult.isEmpty()) {
            log.debug("Found QR data in MERCHANT table");
            return QRDataDTO.fromMap(merchantResult, "MERCHANT");
        }

        log.debug("No QR data found for receiverId: {}", receiverId);
        return null;
    }

    @Override
    public boolean existsCustomerByUsername(String userName) {
        log.debug("Checking if customer exists with username: {}", userName);
        int result = appCustomerRepository.existsMepomByUsername(userName);
        return result > 0;
    }

    @Override
    public ResultRes<?> findAllCustomers(Pageable pageable) {
        try {
            Page<AppCustomer> appCustomerPage = appCustomerRepository.findAll(pageable);
            if (appCustomerPage.getTotalElements() > 0) {
                log.info("{find_all_customer Successful}");
                final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
                return new ResultRes<>(header, appCustomerPage);
            } else {
                log.info("{find_all_customer No data found}");
                final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "No customers found");
                return new ResultRes<>(header, appCustomerPage);
            }
        } catch (Exception e) {
            log.error("{find_all_customer error}: {}", e.getMessage());
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "[GG]Checking code " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    // @Override
    // public ResponseEntity<?> getAllCustomersResponse() {
    // try {
    // List<com.la.apb.mobileservice.Entity.AppCustomer> customers =
    // findAllCustomers();
    // Map<String, Object> response = new HashMap<>();
    // response.put("status", "success");
    // response.put("code", 200);
    // response.put("data", customers);
    // response.put("count", customers.size());
    // return ResponseEntity.ok(response);
    // } catch (Exception e) {
    // log.error("Error fetching all customers", e);
    // return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
    // .body(buildErrorResponse("Error fetching all customers: " + e.getMessage()));
    // }
    // }
    @Override
    public ResultRes<?> getQRDataResponse(String receiverId) {
        try {
            QRDataDTO data = findQRByReceiverId(receiverId);
            if (data != null) {
                log.info("Successfully found QR data for receiverId: {}", receiverId);
                final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
                return new ResultRes<>(header, data);
            }
            log.info("QR data not found for receiverId: {}", receiverId);
            final HeaderRes header = initializeRes.initializeError04("4004",
                    "QR data not found for receiverId: " + receiverId);
            return new ResultRes<>(header, null);
        } catch (Exception e) {
            log.error("Error fetching QR data for receiverId: {}", receiverId, e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching QR data: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getQRMyDynamicResponse(String receiverId) {
        try {
            Map<String, Object> data = findQRMyDynamic(receiverId);
            if (data != null && !data.isEmpty()) {
                log.info("Successfully found QR Dynamic data for receiverId: {}", receiverId);
                final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
                return new ResultRes<>(header, data);
            }
            log.info("QR Dynamic data not found for receiverId: {}", receiverId);
            final HeaderRes header = initializeRes.initializeError04("4004",
                    "QR Dynamic data not found for receiverId: " + receiverId);
            return new ResultRes<>(header, null);
        } catch (Exception e) {
            log.error("Error fetching QR Dynamic data for receiverId: {}", receiverId, e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching QR Dynamic data: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getQRMyStaticResponse(String receiverId) {
        try {
            Map<String, Object> data = findQRMyStatic(receiverId);
            if (data != null && !data.isEmpty()) {
                log.info("Successfully found QR Static data for receiverId: {}", receiverId);
                final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
                return new ResultRes<>(header, data);
            }
            log.info("QR Static data not found for receiverId: {}", receiverId);
            final HeaderRes header = initializeRes.initializeError04("4004",
                    "QR Static data not found for receiverId: " + receiverId);
            return new ResultRes<>(header, null);
        } catch (Exception e) {
            log.error("Error fetching QR Static data for receiverId: {}", receiverId, e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching QR Static data: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getQRMerchantResponse(String receiverId) {
        try {
            Map<String, Object> data = findQRMerchant(receiverId);
            if (data != null && !data.isEmpty()) {
                log.info("Successfully found QR Merchant data for receiverId: {}", receiverId);
                final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
                return new ResultRes<>(header, data);
            }
            log.info("QR Merchant data not found for receiverId: {}", receiverId);
            final HeaderRes header = initializeRes.initializeError04("4004",
                    "QR Merchant data not found for receiverId: " + receiverId);
            return new ResultRes<>(header, null);
        } catch (Exception e) {
            log.error("Error fetching QR Merchant data for receiverId: {}", receiverId, e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching QR Merchant data: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    // ========== NEW METHODS FOR SELECT ALL ==========

    @Override
    public List<QRDataDTO> findAllDynamicQR() {
        log.info("Fetching all Dynamic QR codes");
        List<Map<String, Object>> results = qrMyDynamicRepository.findAllDynamicQR();
        return results.stream()
                .map(data -> QRDataDTO.fromMap(data, "DYNAMIC"))
                .collect(Collectors.toList());
    }

    @Override
    public List<QRDataDTO> findAllStaticQR() {
        log.info("Fetching all Static QR codes");
        List<Map<String, Object>> results = qrMyStaticRepository.findAllStaticQR();
        return results.stream()
                .map(data -> QRDataDTO.fromMap(data, "STATIC"))
                .collect(Collectors.toList());
    }

    @Override
    public List<QRDataDTO> findAllMerchantQR() {
        log.info("Fetching all Merchant QR codes");
        List<Map<String, Object>> results = qrMerchantRepository.findAllMerchantQR();
        return results.stream()
                .map(data -> QRDataDTO.fromMap(data, "MERCHANT"))
                .collect(Collectors.toList());
    }

    @Override
    public List<QRDataDTO> findAllQRCodes() {
        log.info("Fetching all QR codes from all tables");
        List<QRDataDTO> allQRCodes = new ArrayList<>();

        allQRCodes.addAll(findAllDynamicQR());
        allQRCodes.addAll(findAllStaticQR());
        allQRCodes.addAll(findAllMerchantQR());

        log.info("Total QR codes found: {}", allQRCodes.size());
        return allQRCodes;
    }

    @Override
    public List<QRDataDTO> findAllDynamicQRWithPagination(int page, int size) {
        log.info("Fetching Dynamic QR codes with pagination - page: {}, size: {}", page, size);
        int offset = page * size;
        List<Map<String, Object>> results = qrMyDynamicRepository.findAllDynamicQRWithPagination(offset, size);
        return results.stream()
                .map(data -> QRDataDTO.fromMap(data, "DYNAMIC"))
                .collect(Collectors.toList());
    }

    @Override
    public List<QRDataDTO> findAllDynamicQRByStatus(String status) {
        log.info("Fetching Dynamic QR codes by status: {}", status);
        List<Map<String, Object>> results = qrMyDynamicRepository.findAllDynamicQRByStatus(status);
        return results.stream()
                .map(data -> QRDataDTO.fromMap(data, "DYNAMIC"))
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, Long> getQRCodeCounts() {
        log.info("Fetching QR code counts from all tables");
        Map<String, Long> counts = new HashMap<>();
        counts.put("dynamic", qrMyDynamicRepository.countAllDynamicQR());
        counts.put("static", qrMyStaticRepository.countAllStaticQR());
        counts.put("merchant", qrMerchantRepository.countAllMerchantQR());
        counts.put("total", counts.values().stream().mapToLong(Long::longValue).sum());
        return counts;
    }

    // ========== NEW RESPONSE METHODS FOR SELECT ALL ==========

    @Override
    public ResultRes<?> getAllDynamicQRResponse() {
        try {
            List<QRDataDTO> data = findAllDynamicQR();
            log.info("Successfully fetched {} Dynamic QR codes", data.size());
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, data);
        } catch (Exception e) {
            log.error("Error fetching all Dynamic QR codes", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching all Dynamic QR codes: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getAllStaticQRResponse() {
        try {
            List<QRDataDTO> data = findAllStaticQR();
            log.info("Successfully fetched {} Static QR codes", data.size());
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, data);
        } catch (Exception e) {
            log.error("Error fetching all Static QR codes", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching all Static QR codes: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getAllMerchantQRResponse() {
        try {
            List<QRDataDTO> data = findAllMerchantQR();
            log.info("Successfully fetched {} Merchant QR codes", data.size());
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, data);
        } catch (Exception e) {
            log.error("Error fetching all Merchant QR codes", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching all Merchant QR codes: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getAllQRCodesResponse() {
        try {
            List<QRDataDTO> data = findAllQRCodes();
            log.info("Successfully fetched {} QR codes from all tables", data.size());
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, data);
        } catch (Exception e) {
            log.error("Error fetching all QR codes from all tables", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching all QR codes: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getAllDynamicQRWithPaginationResponse(int page, int size) {
        try {
            List<QRDataDTO> data = findAllDynamicQRWithPagination(page, size);
            Map<String, Object> paginationInfo = new HashMap<>();
            paginationInfo.put("data", data);
            paginationInfo.put("page", page);
            paginationInfo.put("size", size);
            paginationInfo.put("totalCount", qrMyDynamicRepository.countAllDynamicQR());
            log.info("Successfully fetched {} Dynamic QR codes with pagination", data.size());
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, paginationInfo);
        } catch (Exception e) {
            log.error("Error fetching Dynamic QR codes with pagination", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching Dynamic QR codes with pagination: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getAllDynamicQRByStatusResponse(String status) {
        try {
            List<QRDataDTO> data = findAllDynamicQRByStatus(status);
            log.info("Successfully fetched {} Dynamic QR codes by status: {}", data.size(), status);
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, data);
        } catch (Exception e) {
            log.error("Error fetching Dynamic QR codes by status: {}", status, e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching Dynamic QR codes by status: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public ResultRes<?> getQRCodeCountsResponse() {
        try {
            Map<String, Long> counts = getQRCodeCounts();
            log.info("Successfully fetched QR code counts");
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, counts);
        } catch (Exception e) {
            log.error("Error fetching QR code counts", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching QR code counts: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    // ========== CUSTOMER PROFILE METHODS ==========

    @Override
    public Map<String, Object> findCustomerProfile(Long customerId, String langCode) {
        log.debug("Finding customer profile for customerId: {} with langCode: {}", customerId, langCode);
        log.info("Finding customer profile for customerId: {}", customerId);
        return customerProfileRepository.findCustomerProfileByCustomerId(customerId, langCode);

    }

    @Override
    public ResultRes<?> getCustomerProfileResponse(Long customerId, String langCode) {
        try {
            Map<String, Object> data = findCustomerProfile(customerId, langCode);
            if (data != null && !data.isEmpty()) {
                log.info("Successfully found customer profile for customerId: {}", customerId);
                final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
                return new ResultRes<>(header, data);
            }
            log.info("Customer profile not found for customerId: {}", customerId);
            final HeaderRes header = initializeRes.initializeError04("4004",
                    "Customer profile not found for customerId: " + customerId);
            return new ResultRes<>(header, null);
        } catch (Exception e) {
            log.error("Error fetching customer profile for customerId: {}", customerId, e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching customer profile: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }

    @Override
    public List<Map<String, Object>> findAllCustomerProfiles(String langCode) {
        log.debug("Finding all customer profiles with langCode: {}", langCode);
        return customerProfileRepository.findAllCustomerProfiles(langCode);
    }

    @Override
    public ResultRes<?> getAllCustomerProfilesResponse(String langCode) {
        try {
            List<Map<String, Object>> data = findAllCustomerProfiles(langCode);
            log.info("Successfully fetched {} customer profiles", data.size());
            final HeaderRes header = initializeRes.initializeIsSuccess01("0000", "Successfully");
            return new ResultRes<>(header, data);
        } catch (Exception e) {
            log.error("Error fetching all customer profiles", e);
            final HeaderRes header = initializeRes.initializeError04WithReceiveCode("5000", "",
                    "Error fetching all customer profiles: " + e.getMessage());
            return new ResultRes<>(header, null);
        }
    }
}
