package com.api.epharmacy.io.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.api.epharmacy.io.entity.InventoryTransactionDetailEntity;

public interface InventoryTransactionDetailRepository extends JpaRepository<InventoryTransactionDetailEntity, Long>{

	InventoryTransactionDetailEntity findByInventoryTransactionDetailId(long inventoryTransactionDetailId);

	Page<InventoryTransactionDetailEntity> findByInventoryId(long inventoryId, Pageable pageableRequest);

}
