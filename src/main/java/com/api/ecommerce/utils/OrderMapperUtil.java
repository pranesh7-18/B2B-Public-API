package com.api.ecommerce.utils;

import java.util.ArrayList;
import java.util.List;

import com.api.ecommerce.dtos.OrderDTO;
import com.api.ecommerce.dtos.ResponseProductDTO;
import com.api.ecommerce.models.OrderEntity;
import com.api.ecommerce.models.OrderProductsEntity;
import com.api.ecommerce.models.ProductEntity;

public class OrderMapperUtil {

	public static OrderDTO toDTO(OrderEntity orderEntity)
	{
		List<OrderProductsEntity> orderProductList = orderEntity.getOrderProducts();
		List<ResponseProductDTO> productDTOList = new ArrayList<>();
		double amount = 0;
		
		for(OrderProductsEntity orderProduct : orderProductList)
		{
			ProductEntity product = orderProduct.getProduct();
			amount+=product.getPrice()*orderProduct.getQuantity();
			productDTOList.add(ProductMapperUtil.toDTO(product));
		}
		
		return new OrderDTO(
					orderEntity.getId(),
					orderEntity.getUser().getId(),
					productDTOList,
					orderEntity.getPayment(),
					orderEntity.getStatus(),
					(orderEntity.getAmount()==null)?amount:orderEntity.getAmount(),
					orderEntity.getCreatedAt(),
					orderEntity.getUpdatedAt()
					);
	}
	
	public static List<OrderDTO> toDTO(List<OrderEntity> orderEntityList)
	{
		List<OrderDTO> orderDTOList = new ArrayList<>();
		for(OrderEntity orderEntity : orderEntityList)
		{
			orderDTOList.add(toDTO(orderEntity));
		}
		return orderDTOList;
	}
	
}
