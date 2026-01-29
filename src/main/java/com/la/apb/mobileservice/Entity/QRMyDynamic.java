package com.la.apb.mobileservice.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "TB_QR_MY_DYNAMIC", schema = "MOBILE_BANKING_APP")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QRMyDynamic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ACCOUNT_CCY")
    private String accountCcy;

    @Column(name = "ACCOUNT_NAME")
    private String accountName;

    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;

    @Column(name = "AID")
    private String aid;

    @Column(name = "AMOUNT")
    private BigDecimal amount;

    @Column(name = "COUNTRY_CODE")
    private String countryCode;

    @Column(name = "MERCHANT_CITY")
    private String merchantCity;

    @Column(name = "CREATE_AT")
    private LocalDateTime createAt;

    @Column(name = "CURRENCY")
    private String currency;

    @Column(name = "IIN")
    private String iin;

    @Column(name = "MEMBER")
    private String member;

    @Column(name = "PAYMENT_TYPE")
    private String paymentType;

    @Column(name = "PFI")
    private String pfi;

    @Column(name = "PIM")
    private String pim;

    @Column(name = "PURPOSE")
    private String purpose;

    @Column(name = "QR_CODE", columnDefinition = "TEXT")
    private String qrCode;

    @Column(name = "RECEIVER_ID")
    private String receiverId;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "USERNAME")
    private String username;
}
