
package com.classicbusinessmodel.classicbusinessmodel.repository;

import com.classicbusinessmodel.classicbusinessmodel.entity.Payment;
import com.classicbusinessmodel.classicbusinessmodel.entity.PaymentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, PaymentId> {

    List<Payment> findById_CustomerNumberOrderByPaymentDateDesc(
            Integer customerNumber
    );
}
