package com.api.epharmacy.io.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.epharmacy.io.entity.CustomerPurchasedInventoryEntity;
import com.api.epharmacy.io.entity.OrderEntity;

@Repository
public interface CustomerPurchasedInventoryRepository extends JpaRepository<CustomerPurchasedInventoryEntity, Long>{
	CustomerPurchasedInventoryEntity findByCustomerPurchasedInventoryIdAndIsDeleted(
			Integer customerPurchasedInventoryId, boolean b);

	CustomerPurchasedInventoryEntity findByCustomerPurchasedInventoryIdAndIsDeleted(long customerPurchasedInventoryId,
			boolean b);

	List<CustomerPurchasedInventoryEntity> findByCustomerIdAndIsDeleted(String name, boolean b);	
}
