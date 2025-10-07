package com.api.ecommerce.specifications;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.api.ecommerce.models.ProductEntity;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class ProductSpecification implements Specification<ProductEntity> {

	private static final long serialVersionUID = -8270414339325208434L;
	
	private final String title;
	private final String category;
	private final Double minPrice;
	private final Double maxPrice;
	private final String company;
	

	public ProductSpecification(String title, String category, Double minPrice, Double maxPrice, String company) {
		super();
		this.title = title;
		this.category = category;
		this.minPrice = minPrice;
		this.maxPrice = maxPrice;
		this.company = company;
	}


	@Override
	public Predicate toPredicate(Root<ProductEntity> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
		
		List<Predicate> predicateList = new ArrayList<>();
		
		if(title!=null && !title.isBlank())				predicateList.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), "%"+title.toLowerCase()+"%"));
		if(category!=null && !category.isBlank())		predicateList.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("category")), "%"+category.toLowerCase()+"%"));
		if(minPrice!=null)								predicateList.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), minPrice));
		if(maxPrice!=null)								predicateList.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), maxPrice));
		if(company!=null && !company.isBlank())			predicateList.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("vendor").get("company")),"%"+company.toLowerCase()+"%"));
		
		return criteriaBuilder.and(predicateList.toArray(new Predicate[0]));
	}

}
