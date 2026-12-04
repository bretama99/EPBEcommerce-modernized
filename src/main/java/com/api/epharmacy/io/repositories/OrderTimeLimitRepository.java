package com.api.epharmacy.io.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.epharmacy.io.entity.OrderTimeLimitEntity;

@Repository
public interface OrderTimeLimitRepository extends JpaRepository<OrderTimeLimitEntity, Integer> {
	
	
	OrderTimeLimitEntity findTopByIsDeletedOrderByOrderTimeLimitIdDesc(boolean b);
	
	OrderTimeLimitEntity findByOrderTimeLimitIdAndIsDeleted(Integer orderTimeLimitId, boolean b);

	OrderTimeLimitEntity findTopByIsDeleted(boolean b);
	

}
