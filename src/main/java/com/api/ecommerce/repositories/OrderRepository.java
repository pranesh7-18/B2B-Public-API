package com.api.ecommerce.repositories;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.api.ecommerce.models.OrderEntity;

import jakarta.transaction.Transactional;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity,Long> {
	

	@EntityGraph(attributePaths= {"orderProducts","orderProducts.product","orderProducts.product.vendor"})//if use Pageable use EntityGraph instead of LEFT JOIN Query
	@Query("SELECT o FROM OrderEntity o "
			+ "WHERE o.user.id = :userId")
	Page<OrderEntity> findAllByUserId(@Param("userId") Long userId, Pageable pageable);

	
	@Query("SELECT o FROM OrderEntity o "
			+ "LEFT JOIN FETCH o.orderProducts op "
			+ "LEFT JOIN FETCH op.product p "
			+ "LEFT JOIN FETCH p.vendor "
			+ "WHERE o.user.id = :userId AND o.id = :orderId ")
	Optional<OrderEntity> findByUseridAndOrderidWithProducts(@Param("userId") Long userId,@Param("orderId") Long orderId);
	
	@Query("SELECT o FROM OrderEntity o "
			+ "WHERE o.id = :orderId AND o.user.id = :userId AND o.status = 'pending' ")
	Optional<OrderEntity> findByIdAndUserIdIfPending(@Param("userId") Long userId,@Param("orderId") Long orderId);
	
	@Modifying
	@Transactional
	@Query("UPDATE OrderProductsEntity op "
			+ "SET op.quantity = :quantity "
			+ "WHERE op.order.user.id = :userId AND op.order.id = :orderId AND op.order.status = 'pending'  AND op.product.id = :productId ")
	int addExistingProduct(@Param("userId") Long userId,@Param("orderId") Long orderId,@Param("productId") Long productId,@Param("quantity") Integer quantity);

	@Modifying
	@Transactional
	@Query("DELETE FROM OrderProductsEntity op "
			+ "WHERE op.order.user.id = :userId AND op.order.id = :orderId AND op.order.status = 'pending'  AND op.product.id = :productId ")
	int removeProductFromOrder(@Param("userId") Long userId,@Param("orderId") Long orderId,@Param("productId") Long productId);
	
	@Modifying
	@Transactional
	@Query("DELETE FROM OrderEntity o "
			+ "WHERE o.user.id = :userId AND o.id = :orderId AND o.status = 'pending' ")
	int deleteOrderByOrderId(@Param("userId") Long userId,@Param("orderId") Long orderId);
	
}
