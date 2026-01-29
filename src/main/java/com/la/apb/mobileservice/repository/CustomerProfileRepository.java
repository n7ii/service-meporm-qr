package com.la.apb.mobileservice.repository;

import com.la.apb.mobileservice.Entity.AppCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface CustomerProfileRepository extends JpaRepository<AppCustomer, Long> {

        /**
         * Find customer profile with document details by customer ID
         * 
         * @param customerId the customer ID to search
         * @param langCode   the language code for document type name
         * @return Map containing customer profile data fields
         */
        @Query(value = "SELECT mpc.CUSTOMER_ID as customerId,\n" +
                        "mpc.USER_NAME as username,\n"+
                        "       mpcp.CUSTOMER_PROFILE_ID as customerProfileId,\n" +
                        "       mpcp.RF_DOC_TYPE_ID as rfDocTypeId,\n" +
                        "       mrdtd.RF_DOC_TYPE_NAME as rfDocTypeName,\n" +
                        "       mpcp.RF_DOC_NO as rfDocNo,\n" +
                        "       mpcp.PROFILE_PHOTO as profilePhoto,\n" +
                        "       mpcp.RF_DOC_PHOTO1 as rfDocPhoto1,\n" +
                        "       mpcp.RF_DOC_PHOTO2 as rfDocPhoto2,\n" +
                        "       mpcp.SHORT_VIDEO as shortVideo\n" +
                        "FROM MOBILE_BANKING_APP.TB_APP_CUSTOMER mpc\n" +
                        "         INNER JOIN MOBILE_BANKING_APP.TB_APP_CUSTOMER_PROFILE mpcp\n" +
                        "                    ON mpc.PROFILE_ID = mpcp.CUSTOMER_PROFILE_ID\n" +
                        "         INNER JOIN MOBILE_BANKING_APP.TB_APP_REFERENCE_DOC_TYPE_DETAIL mrdtd\n" +
                        "                    ON mpcp.RF_DOC_TYPE_ID = mrdtd.RF_DOC_TYPE_ID\n" +
                        "WHERE mrdtd.LANG_CODE = :langCode AND mpc.CUSTOMER_ID = :customerId", nativeQuery = true)
        Map<String, Object> findCustomerProfileByCustomerId(
                        @Param("customerId") Long customerId,
                        @Param("langCode") String langCode);

        /**
         * Find all customer profiles with document details
         * 
         * @param langCode the language code for document type name
         * @return List of Maps containing customer profile data fields
         */
        @Query(value = "SELECT mpc.CUSTOMER_ID as customerId,\n" +
                        "       mpcp.CUSTOMER_PROFILE_ID as customerProfileId,\n" +
                        "       mpcp.RF_DOC_TYPE_ID as rfDocTypeId,\n" +
                        "       mrdtd.RF_DOC_TYPE_NAME as rfDocTypeName,\n" +
                        "       mpcp.RF_DOC_NO as rfDocNo,\n" +
                        "       mpcp.PROFILE_PHOTO as profilePhoto,\n" +
                        "       mpcp.RF_DOC_PHOTO1 as rfDocPhoto1,\n" +
                        "       mpcp.RF_DOC_PHOTO2 as rfDocPhoto2,\n" +
                        "       mpcp.SHORT_VIDEO as shortVideo\n" +
                        "FROM MOBILE_BANKING_APP.TB_APP_CUSTOMER mpc\n" +
                        "         INNER JOIN MOBILE_BANKING_APP.TB_APP_CUSTOMER_PROFILE mpcp\n" +
                        "                    ON mpc.PROFILE_ID = mpcp.CUSTOMER_PROFILE_ID\n" +
                        "         INNER JOIN MOBILE_BANKING_APP.TB_APP_REFERENCE_DOC_TYPE_DETAIL mrdtd\n" +
                        "                    ON mpcp.RF_DOC_TYPE_ID = mrdtd.RF_DOC_TYPE_ID\n" +
                        "WHERE mrdtd.LANG_CODE = :langCode", nativeQuery = true)
        List<Map<String, Object>> findAllCustomerProfiles(@Param("langCode") String langCode);
}
