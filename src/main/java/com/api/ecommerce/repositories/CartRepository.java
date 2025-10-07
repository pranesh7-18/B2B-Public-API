package com.api.ecommerce.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.api.ecommerce.models.CartEntity;

import jakarta.transaction.Transactional;

@Repository
public interface CartRepository extends JpaRepository<CartEntity, Long> {

	@Query("SELECT c FROM CartEntity c "
			+ "LEFT JOIN FETCH c.cartProducts cp "
			+ "LEFT JOIN FETCH cp.product p "
			+ "LEFT JOIN FETCH p.vendor "
			+ "WHERE c.user.id = :userId ")
	public Optional<CartEntity> findbyUserId(Long userId);
	
	@Modifying
	@Transactional
	@Query("DELETE FROM CartProductsEntity cp "
			+ "WHERE cp.cart.user.id = :userId AND cp.product.id = :productId")
	public int deleteProduct(Long userId,Long productId);

	
	@Modifying
	@Transactional
	@Query("DELETE FROM CartProductsEntity cp "
			+ "WHERE cp.cart.user.id = :userId ")
	public int clearCart(Long userId);
	
}
