package com.api.ecommerce.utils;

import java.util.List;

import com.api.ecommerce.dtos.ResponseProductDTO;
import com.api.ecommerce.dtos.VendorDTO;
import com.api.ecommerce.models.ProductEntity;
import com.api.ecommerce.models.VendorEntity;

public class VendorMapperUtil {

	public static VendorDTO toDTO(VendorEntity vendorEntity) {
		
		List<ProductEntity> productEntityList = vendorEntity.getProducts();
		List<ResponseProductDTO> productDTOList = ProductMapperUtil.toDTO(productEntityList);
		
		return new VendorDTO(
					vendorEntity.getId(),
					vendorEntity.getUser().getId(),
					vendorEntity.getCompany(),
					productDTOList
				);
	}
	
	
}
