package com.api.ecommerce.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.api.ecommerce.models.ProductEntity;
import com.api.ecommerce.models.VendorEntity;

import jakarta.transaction.Transactional;

@Repository
public interface VendorRepository extends JpaRepository<VendorEntity, Long> {
	
	Optional<VendorEntity> findByUserId(Long userId);
	
	@Query("SELECT p from ProductEntity p "
			+ "WHERE p.vendor.user.id = :userId AND p.id = :productId")
	Optional<ProductEntity> findProductById(@Param("userId") Long userId,@Param("productId") Long productId);
	
	@Modifying
	@Transactional
	@Query("DELETE FROM VendorEntity v "
			+ "WHERE v.user.id = :userId")
	int deleteByUserId(@Param("userId") Long userId);


	@Modifying
	@Transactional
	@Query("UPDATE VendorEntity v "
			+ "SET v.company = :company "
			+ "WHERE v.user.id = :userId ")
	int editCompanyName(@Param("userId") Long userId,@Param("company") String company);


}
