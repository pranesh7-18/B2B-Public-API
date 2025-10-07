package com.api.ecommerce.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.api.ecommerce.dtos.OrderDTO;
import com.api.ecommerce.security.CurrentUserInformation;
import com.api.ecommerce.services.OrderService;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	
	private final OrderService orderService;
	
	@Autowired
	public OrderController(OrderService orderService) {
		super();
		this.orderService = orderService;
	}
	
	@GetMapping
	public ResponseEntity<List<OrderDTO>> getAllOrders(
										@RequestParam(required=false,defaultValue="0")
										@PositiveOrZero(message="Page must be greater than or equal to 0")
										int page,
										@RequestParam(required=false,defaultValue="5")
										@PositiveOrZero(message="Size of Page must be greater than or equal to 0")
										@Max(value=10,message="Size of page must be less than or equal to 50")
										int size,
										@RequestParam(required=false,defaultValue="updatedAt")
										String column,
										@RequestParam(required=false,defaultValue="DESC")
										Direction direction)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
		Pageable pageable = PageRequest.of(page, size, direction, column);
		List<OrderDTO> orders = orderService.getAllOrders(userInfo.getId(),pageable);
		return ResponseEntity.ok(orders);
	}

	@GetMapping("/{orderId}")
	public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long orderId)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
		OrderDTO order = orderService.getOrderById(userInfo.getId(), orderId);
		return ResponseEntity.ok(order);
	}
	
	@PostMapping
	public ResponseEntity<OrderDTO> createOrder()
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
		OrderDTO order = orderService.createOrder(userInfo.getId());
		return ResponseEntity.status(HttpStatus.CREATED).body(order);
	}
	
	@PostMapping("checkout/{orderId}")
	public ResponseEntity<OrderDTO> checkoutOrderById(@PathVariable Long orderId)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
		OrderDTO order = orderService.checkoutOrder(userInfo.getId(), orderId);
		return ResponseEntity.ok(order);
	}
	
	@PatchMapping
	public ResponseEntity<OrderDTO> addProductToOrder(
													  @RequestParam(required=true) Long orderId,
													  @RequestParam(required=true) Long productId,
													  @RequestParam(required=true) Integer quantity
													 )
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
		OrderDTO order = orderService.addProductsToOrder(userInfo.getId(),orderId,productId,quantity);
		return ResponseEntity.ok(order);
	}
	
	@DeleteMapping
	public ResponseEntity<?> removeProductFromOrder(@RequestParam(required=true) Long orderId,@RequestParam(required=true) Long productId)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
		orderService.removeProductFromOrder(userInfo.getId(), orderId, productId);
		return ResponseEntity.noContent().build();
	}
	
	@DeleteMapping("/{orderId}")
	public ResponseEntity<?> deleteOrder(@PathVariable Long orderId)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
		orderService.deleteOrder(userInfo.getId(), orderId);
		
		return ResponseEntity.noContent().build();
	}
}
