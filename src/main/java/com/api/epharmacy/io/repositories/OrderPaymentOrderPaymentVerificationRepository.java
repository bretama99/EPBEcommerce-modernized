package com.api.epharmacy.io.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.epharmacy.io.entity.OrderPaymentOrderPaymentVerificationEntity;

@Repository
public interface OrderPaymentOrderPaymentVerificationRepository extends JpaRepository<OrderPaymentOrderPaymentVerificationEntity, Long> {
	
	List<OrderPaymentOrderPaymentVerificationEntity> findByOrderPaymentVerificationIdAndIsDeleted(
	        long orderPaymentVerificationId, boolean b);
	
}
