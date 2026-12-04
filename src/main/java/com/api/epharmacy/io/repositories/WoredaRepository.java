package com.api.epharmacy.io.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.api.epharmacy.io.entity.WoredaEntity;


public interface WoredaRepository extends JpaRepository<WoredaEntity, Integer> {

	Page<WoredaEntity> findByIsDeleted(boolean b, Pageable pageableRequest);

	WoredaEntity findByWoredaIdAndIsDeleted(Integer woredaId, boolean b);

	List<WoredaEntity> findByZoneIdAndNameAndIsDeleted(Integer zoneId, String name, boolean b);

	Page<WoredaEntity> findByIsDeletedAndNameContaining(boolean b, String searchKey, Pageable pageableRequest);


}
