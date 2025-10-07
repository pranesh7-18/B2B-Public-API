package com.api.ecommerce.utils;

import java.util.ArrayList;
import java.util.List;

import com.api.ecommerce.dtos.CartDTO;
import com.api.ecommerce.dtos.ResponseProductDTO;
import com.api.ecommerce.models.CartEntity;
import com.api.ecommerce.models.CartProductsEntity;
import com.api.ecommerce.models.ProductEntity;

public class CartMapperUtil {
	public static CartDTO toDTO(CartEntity cartEntity)
	{
		Long userId = cartEntity.getUser().getId();
		double totalPrice = 0;
		List<CartProductsEntity> cartProductsList = cartEntity.getCartProducts();
		List<ResponseProductDTO> productDTOList = new ArrayList<>();
		
		for(CartProductsEntity cartProducts : cartProductsList)
		{
			ProductEntity product = cartProducts.getProduct();
			totalPrice+=product.getPrice();
			productDTOList.add(ProductMapperUtil.toDTO(product));
		}
		
		return new CartDTO(
				cartEntity.getId(),
				userId,
				productDTOList,
				totalPrice,
				cartEntity.getCreatedAt(),
				cartEntity.getUpdatedAt()
				);
	}
}
