package com.api.epharmacy.io.repositories;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import com.api.epharmacy.io.entity.InventoryCostPriceListEntity;

public interface InventoryCostPriceListRepository extends JpaRepository<InventoryCostPriceListEntity, Long> {

	InventoryCostPriceListEntity findByInventoryIdAndCostOfInventory(long inventoryId, double d);
	
	List<InventoryCostPriceListEntity> findByInventoryId(long inventoryId);
		
	List<InventoryCostPriceListEntity> findByInventoryId(long inventoryId, Sort ascending);

	InventoryCostPriceListEntity findTopByInventoryIdAndIsDeletedOrderByInventoryCostPriceListIdDesc(long inventoryId, boolean isDeleted);
}

