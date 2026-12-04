package com.api.epharmacy.io.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.epharmacy.io.entity.RejectedPaymentReasonEntity;

@Repository
public interface RejectedPaymentRepository extends JpaRepository<RejectedPaymentReasonEntity, Integer> {
	
	List<RejectedPaymentReasonEntity> findByOrderPaymentVerificationIdAndIsDeleted(long orderPaymentVerificationId,
	        boolean b);
	
}
