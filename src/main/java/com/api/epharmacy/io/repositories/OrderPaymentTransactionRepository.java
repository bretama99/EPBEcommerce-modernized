package com.api.epharmacy.io.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.epharmacy.io.entity.OrderPaymentTransactionEntity;

public interface OrderPaymentTransactionRepository extends JpaRepository<OrderPaymentTransactionEntity, Long> {
	
	List<OrderPaymentTransactionEntity> findByOrderPaymentVerificationIdAndIsDeleted(long orderPaymentVerificationId,
	        boolean b);
	
}
