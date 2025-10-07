package com.api.ecommerce.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.api.ecommerce.dtos.OrderDTO;
import com.api.ecommerce.exceptions.ResourceConflictException;
import com.api.ecommerce.exceptions.ResourceNotFoundException;
import com.api.ecommerce.models.OrderEntity;
import com.api.ecommerce.models.OrderProductId;
import com.api.ecommerce.models.OrderProductsEntity;
import com.api.ecommerce.models.ProductEntity;
import com.api.ecommerce.models.UserEntity;
import com.api.ecommerce.repositories.OrderRepository;
import com.api.ecommerce.repositories.ProductRepository;
import com.api.ecommerce.repositories.UserRepository;
import com.api.ecommerce.utils.OrderMapperUtil;

@Service
public class OrderService {
	
	private final OrderRepository orderRepository;
	private final UserRepository userRepository;
	private final ProductRepository productRepository;

	@Autowired
	public OrderService(OrderRepository orderRepository, UserRepository userRepository, ProductRepository productRepository) {
		super();
		this.orderRepository = orderRepository;
		this.userRepository = userRepository;
		this.productRepository = productRepository;
	}
	
	public List<OrderDTO> getAllOrders(Long userId, Pageable pageable)
	{
		Page<OrderEntity> pageList = orderRepository.findAllByUserId(userId,pageable);
		List<OrderEntity> orderEntityList = pageList.getContent();
		List<OrderDTO> orderDTOList = OrderMapperUtil.toDTO(orderEntityList);
		return orderDTOList;
	}
	
	public OrderDTO getOrderById(Long userId,Long orderId)
	{
		OrderEntity orderEntity = orderRepository.findByUseridAndOrderidWithProducts(userId,orderId)
												 .orElseThrow(()->new ResourceNotFoundException("Order with orderId "+orderId+" not found"));
		OrderDTO orderDTO = OrderMapperUtil.toDTO(orderEntity);
		
		return orderDTO;
	}
	
	public OrderDTO createOrder(Long userId)
	{
		UserEntity user = userRepository.findByIdOptimized(userId).orElseThrow(()->new ResourceNotFoundException("User with userId "+userId+" not found"));
		OrderEntity order = new OrderEntity(user);
		
		OrderEntity createdOrder = orderRepository.save(order);
		OrderDTO createdOrderDTO = OrderMapperUtil.toDTO(createdOrder);
		return createdOrderDTO;
	}
	
	//only can add products to pending orders
	public OrderDTO addProductsToOrder(Long userId,Long orderId,Long productId,Integer quantity)
	{
		ProductEntity productEntity = productRepository.findById(productId)
				.orElseThrow(()->new ResourceNotFoundException("Product with id "+productId+" not found"));
		
		int rowsAffected = orderRepository.addExistingProduct(userId, orderId, productId, quantity);
		
		OrderEntity orderEntity = orderRepository.findByUseridAndOrderidWithProducts(userId,orderId)
				 .orElseThrow(()->new ResourceNotFoundException("Order with orderId "+orderId+" not found"));
		
		if(rowsAffected!=0)
		{
			OrderDTO updatedOrderDTO = OrderMapperUtil.toDTO(orderEntity);
			return updatedOrderDTO;
		}
		
		
		if(!orderEntity.getStatus().equals("pending")) throw new ResourceConflictException("Only PENDING orderes can be altered");
		
		OrderProductId orderProductId = new OrderProductId(orderId,productId);
		orderEntity.getOrderProducts().add(new OrderProductsEntity(orderProductId,orderEntity,productEntity,quantity));
		
		OrderEntity updatedOrder = orderRepository.save(orderEntity);
		OrderDTO updatedOrderDTO = OrderMapperUtil.toDTO(updatedOrder);
		return updatedOrderDTO;
	}
	
	//only remove products from pending orders
	public void removeProductFromOrder(Long userId,Long orderId,Long productId)
	{
		int rowsAffected = orderRepository.removeProductFromOrder(userId, orderId, productId);
		if(rowsAffected==0) throw new ResourceNotFoundException("Product is not found or request from non-owner of order or Order is Completed");
	}
	
	//only delete pending orders
	public void deleteOrder(Long userId,Long orderId)
	{
		int rowsAffected = orderRepository.deleteOrderByOrderId(userId, orderId);
		if(rowsAffected==0) throw new ResourceNotFoundException("Order with order "+orderId+" does not exist or requested user is not owner of this order or Order is already completed");
	}
	
	//only pending orders can be checked out
	public OrderDTO checkoutOrder(Long userId,Long orderId)
	{
		OrderEntity orderEntity = orderRepository.findByUseridAndOrderidWithProducts(userId,orderId)
				 .orElseThrow(()->new ResourceNotFoundException("Order with orderId "+orderId+" not found"));
		
		if(!orderEntity.getStatus().equals("pending")) throw new ResourceConflictException("Order already Completed");

		List<OrderProductsEntity> orderProducts = orderEntity.getOrderProducts();
		
		if(orderProducts.isEmpty()) throw new ResourceConflictException("Order is empty");
			
		double amount = 0;
		for(OrderProductsEntity orderProduct : orderProducts)
		{
			ProductEntity product = orderProduct.getProduct();
			amount+=product.getPrice()*orderProduct.getQuantity();
		}
		
		
		orderEntity.setAmount(amount);
		orderEntity.setPayment("completed");
		orderEntity.setStatus("confirmed");
		
		OrderEntity updatedOrderEntity = orderRepository.save(orderEntity);
		OrderDTO orderDTO = OrderMapperUtil.toDTO(updatedOrderEntity);
		
		return orderDTO;
	}
}
