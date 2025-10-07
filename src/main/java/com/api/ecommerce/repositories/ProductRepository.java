package com.api.ecommerce.repositories;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.api.ecommerce.models.ProductEntity;

import jakarta.transaction.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long>{
		
	Optional<ProductEntity> findByIdAndVendorUserId(Long productId, Long userId);
	
	@EntityGraph(attributePaths = {"vendor"}) //to eagerly fetch vendor to avoid N+1 , alternate for jpql LEFT JOIN but must use @EntityGraph if pageable is done
	Page<ProductEntity> findAll(Pageable pageable);
	
	@EntityGraph(attributePaths= {"vendor"})
	Page<ProductEntity> findAllByVendorUserId(Long userId, Pageable pageable);
	
	
	@Query("SELECT p FROM ProductEntity p "
			+ "LEFT JOIN FETCH p.vendor v "
			+ "WHERE p.id = :productId")
	Optional<ProductEntity> findById(@Param("productId") Long productId);
	
	@Modifying
	@Transactional
	@Query("DELETE FROM ProductEntity p "
			+ "WHERE p.id = :productId AND p.vendor.user.id = :userId")
	int deleteByIdAndVendorUserId(@Param("productId") Long productId,@Param("userId") Long userId);
	
}
