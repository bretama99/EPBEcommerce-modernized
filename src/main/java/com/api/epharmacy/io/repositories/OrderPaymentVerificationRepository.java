package com.api.epharmacy.io.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.epharmacy.io.entity.OrderPaymentVerificationEntity;

public interface OrderPaymentVerificationRepository extends JpaRepository<OrderPaymentVerificationEntity, Long> {
	
	OrderPaymentVerificationEntity findByOrderPaymentVerificationIdAndIsDeleted(long orderPaymentVerificationId, boolean b);
	
	List<OrderPaymentVerificationEntity> findByOrderIdAndIsDeleted(long orderId, boolean b);

	OrderPaymentVerificationEntity findTopByOrderIdAndStatusAndIsDeleted(long orderId, String string, boolean b);
	
}
