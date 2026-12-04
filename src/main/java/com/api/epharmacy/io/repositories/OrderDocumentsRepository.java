package com.api.epharmacy.io.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.epharmacy.io.entity.OrderPaymentDocumentsEntity;

@Repository
public interface OrderDocumentsRepository extends JpaRepository<OrderPaymentDocumentsEntity, Long>{


	List<OrderPaymentDocumentsEntity> findByOrderPaymentVerificationIdAndIsDeleted(long orderPaymentVerificationId,
	        boolean b);
	
	OrderPaymentDocumentsEntity findByOrderDocumentsIdAndIsDeleted(Long orderDocumentsId, boolean b);
	
}
