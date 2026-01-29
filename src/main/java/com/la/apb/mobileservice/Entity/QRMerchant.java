package com.la.apb.mobileservice.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "TB_QR_MERCHANT", schema = "MOBILE_BANKING_APP")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QRMerchant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "TRANSACTION_CURRENCY_53")
    private String transactionCurrency53;

    @Column(name = "MERCHANT_NAME_59")
    private String merchantName59;

    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;

    @Column(name = "AID_38_00")
    private String aid3800;

    @Column(name = "COUNTRY_CODE_58")
    private String countryCode58;

    @Column(name = "MERCHANT_CITY_90")
    private String merchantCity90;

    @Column(name = "CREATE_AT")
    private LocalDateTime createAt;

    @Column(name = "CCY_CODE")
    private String ccyCode;

    @Column(name = "IIN_38_01")
    private String iin3801;

    @Column(name = "IIN_NAME")
    private String iinName;

    @Column(name = "PAYMENT_TYPE_38_02")
    private String paymentType3802;

    @Column(name = "PAYLOAD_FORMAT_INDICATOR_00")
    private String payloadFormatIndicator00;

    @Column(name = "POINT_OF_INITIATION_METHOD_01")
    private String pointOfInitiationMethod01;

    @Column(name = "QR_CODE", columnDefinition = "TEXT")
    private String qrCode;

    @Column(name = "RECEIVER_ID_38_03")
    private String receiverId3803;

    @Column(name = "STATUS_QR")
    private String statusQr;

    @Column(name = "USERNAME")
    private String username;
}
