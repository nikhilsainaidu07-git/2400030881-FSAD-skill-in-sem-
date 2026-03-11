package com.example.paymentapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.paymentapp.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}