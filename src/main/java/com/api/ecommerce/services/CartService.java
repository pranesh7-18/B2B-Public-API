package com.api.ecommerce.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.ecommerce.dtos.CartDTO;
import com.api.ecommerce.exceptions.ResourceNotFoundException;
import com.api.ecommerce.models.CartEntity;
import com.api.ecommerce.models.CartProductId;
import com.api.ecommerce.models.CartProductsEntity;
import com.api.ecommerce.models.ProductEntity;
import com.api.ecommerce.repositories.CartRepository;
import com.api.ecommerce.repositories.ProductRepository;
import com.api.ecommerce.utils.CartMapperUtil;

@Service
public class CartService {
	
	private final CartRepository cartRepository;
	private final ProductRepository productRepository;

	@Autowired
	public CartService(CartRepository cartRepository, ProductRepository productRepository) {
		super();
		this.cartRepository = cartRepository;
		this.productRepository = productRepository;
	}
	
	public CartDTO getCart(Long userId)
	{
		CartEntity cartEntity = cartRepository.findbyUserId(userId).orElseThrow(()->new ResourceNotFoundException("User with userid "+userId+" not found"));
		CartDTO cartDTO = CartMapperUtil.toDTO(cartEntity); 
		
		return cartDTO;
	}
	
	public CartDTO addProductToCart(Long userId,Long productId)
	{
		CartEntity cart = cartRepository.findbyUserId(userId).orElseThrow(()->new ResourceNotFoundException("User with userid "+userId+" not found"));
		ProductEntity product = productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product with userid "+productId+" not found"));;
		
		CartProductId cartProductId = new CartProductId(cart.getId(),product.getId());
		cart.getCartProducts().add(new CartProductsEntity(cartProductId,cart,product));
		
		CartEntity updatedCart = cartRepository.save(cart);
		CartDTO cartDTO= CartMapperUtil.toDTO(updatedCart);
		return cartDTO;
	}

	public void removeProductFromCart(Long userId,Long productId)
	{
		int rowsAffected = cartRepository.deleteProduct(userId, productId);
		if(rowsAffected == 0) throw new ResourceNotFoundException("Product with userid "+productId+" not found");
	}

	public void clearCart(Long userId)
	{
		cartRepository.clearCart(userId);
	}
}
