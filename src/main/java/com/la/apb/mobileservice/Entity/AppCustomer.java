package com.la.apb.mobileservice.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "TB_APP_CUSTOMER", schema = "MOBILE_BANKING_APP")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppCustomer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "USER_NAME")
    private String userName;
}
