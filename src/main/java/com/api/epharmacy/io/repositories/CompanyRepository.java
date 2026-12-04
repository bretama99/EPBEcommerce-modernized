package com.api.epharmacy.io.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.epharmacy.io.entity.CompanyEntity;

@Repository
public interface CompanyRepository extends JpaRepository<CompanyEntity, Long>{
	
	CompanyEntity findByCompanyId(long companyId);

	Page<CompanyEntity> findByCompanyNameContainingOrLicenceNumberContainingOrTinNumberContainingOrAccountIdContainingOrCompanyStatusContaining(
			String searchKey, String searchKey2, String searchKey3, String searchKey4, String searchKey5,
			Pageable pageableRequest);
}
