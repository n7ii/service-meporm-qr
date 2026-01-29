package com.la.apb.mobileservice.repository;

import com.la.apb.mobileservice.Entity.AppCustomer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

//import java.util.List;

@Repository
public interface AppCustomerRepository extends JpaRepository<AppCustomer, Long> {

    @Query(value = "select exists(select * from MOBILE_BANKING_APP.TB_APP_CUSTOMER where USER_NAME = :userName) status ", nativeQuery = true)
    int existsMepomByUsername(@Param("userName") String userName);

    boolean existsByUserName(String userName);

    @Query(value = "SELECT * FROM MOBILE_BANKING_APP.TB_APP_CUSTOMER",
            countQuery = "SELECT COUNT(*) FROM MOBILE_BANKING_APP.TB_APP_CUSTOMER",
            nativeQuery = true)
    Page<AppCustomer> findAllCustomers(Pageable pageable);



//    Page<AppCustomer> findAllCustomers(Pageable pageable);
}
