package com.api.ecommerce.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.api.ecommerce.models.ProductEntity;

@Repository
public interface ProductSpecificationExecutorRepository extends JpaRepository<ProductEntity,Long>,JpaSpecificationExecutor<ProductEntity> {
	
	@EntityGraph(attributePaths= {"vendor"}) //to fetch eager without this otherwise accessing .getVendor() triggers another query resulting N+1
											// 1 query for find all and N additional getVendor() this too ineffective but now its just 1 query 
	Page<ProductEntity> findAll(Specification<ProductEntity> productSpecification,Pageable pageable);

}
