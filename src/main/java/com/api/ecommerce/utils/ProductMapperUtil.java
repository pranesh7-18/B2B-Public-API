package com.api.ecommerce.utils;

import java.util.ArrayList;
import java.util.List;

import com.api.ecommerce.dtos.ProductDTO;
import com.api.ecommerce.dtos.ResponseProductDTO;
import com.api.ecommerce.models.ProductEntity;
import com.api.ecommerce.models.VendorEntity;

public class ProductMapperUtil {
	public static ResponseProductDTO toDTO(ProductEntity productEntity)
	{
		return new ResponseProductDTO(
							productEntity.getId(),
							productEntity.getTitle(),
							productEntity.getPrice(),
							productEntity.getVendor().getCompany(),
							productEntity.getDescription(),
							productEntity.getCategory(),
							productEntity.getImage(),
							productEntity.getCreatedAt(),
							productEntity.getUpdatedAt()
						);
	}

	public static List<ResponseProductDTO> toDTO(List<ProductEntity> productList) {
		
		List<ResponseProductDTO> result = new ArrayList<>();
		for(ProductEntity productEntity : productList)
		{
			result.add(toDTO(productEntity));
		}
		return result;
	}
	
	public static ProductEntity toEntity(ProductDTO productDTO, VendorEntity vendor)
	{
		return new ProductEntity(
				productDTO.getTitle(),
				productDTO.getPrice(),
				productDTO.getDescription(),
				productDTO.getCategory(),
				productDTO.getImage(),
				vendor
				);
	}
	
	public static List<ProductEntity> toEntity(List<ProductDTO> productList, VendorEntity vendor)
	{
		List<ProductEntity> result = new ArrayList<>();
		for(ProductDTO productDTO: productList)
		{
			result.add(toEntity(productDTO,vendor));
		}
		return result;
	}
}
