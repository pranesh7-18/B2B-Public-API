package com.api.ecommerce.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.ecommerce.dtos.CartDTO;
import com.api.ecommerce.security.CurrentUserInformation;
import com.api.ecommerce.services.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {
	
	private final CartService cartService;
	
	@Autowired
	public CartController(CartService cartService) {
		super();
		this.cartService = cartService;
	}

	@GetMapping
	public ResponseEntity<CartDTO> getCart()
	{
		CurrentUserInformation userInfo =  (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		CartDTO cart = cartService.getCart(userInfo.getId());
		return ResponseEntity.ok(cart);
	}
	
	@PostMapping("/{productId}")
	public ResponseEntity<CartDTO> addProductToCart(@PathVariable Long productId)
	{
		CurrentUserInformation userInfo =  (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		CartDTO cart = cartService.addProductToCart(userInfo.getId(),productId);
		return ResponseEntity.ok(cart);
	}
	
	@DeleteMapping("/{productId}")
	public ResponseEntity<?> removeProductFromCart(@PathVariable Long productId)
	{
		CurrentUserInformation userInfo =  (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		cartService.removeProductFromCart(userInfo.getId(), productId);
		return ResponseEntity.noContent().build();
	}
	
	@PatchMapping("/clear")
	public ResponseEntity<?> clearCart()
	{
		CurrentUserInformation userInfo =  (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		cartService.clearCart(userInfo.getId());
		return ResponseEntity.noContent().build();
	}

}
