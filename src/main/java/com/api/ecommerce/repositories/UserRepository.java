package com.api.ecommerce.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.api.ecommerce.models.UserEntity;

import jakarta.transaction.Transactional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {
	
//if an entity has field OneToOne(mappedBy="",fetch=FetchType.Lazy) then it makes worse because they are always fetched so for that extra queries is run 
//for example in UserEntity cart,vendor need not to be fetched so i marked it lazy but hibernate/jpa always fetches oneToone hence resulting 3 queries making it worse 
//so i explicitly join them using @EntityGraph even if i don't use them and its MUST if it has OneToOne ALWAYS mark it lazy AND ALWAYS use custom method with @EntityGraph 
	
	@EntityGraph(attributePaths= {"vendor","cart"}) //vendor and cart even if not required fetched early because OneToOne fields are always fetched and triggered so we itself fetched to ensure predictable result
	@Query("SELECT u FROM UserEntity u")
	List<UserEntity> findAllOptimized();
	
	@Query("SELECT u FROM UserEntity u "
			+ "LEFT JOIN FETCH u.cart c "
			+ "LEFT JOIN FETCH c.cartProducts cp "
			+ "LEFT JOIN FETCH cp.product where u.id = :userId")
	Optional<UserEntity> findUserWithCart(@Param("userId") Long userId);
	
	
	@EntityGraph(attributePaths= {"vendor","cart"}) //vendor and cart even if not required fetched early because OneToOne fields are always fetched and triggered so we itself fetched to ensure predictable resilt
	@Query("SELECT u FROM UserEntity u WHERE u.id = :userId")
	Optional<UserEntity> findByIdOptimized(@Param("userId") Long userId);
	
	@EntityGraph(attributePaths= {"vendor","cart"}) //vendor and cart even if not required fetched early because OneToOne fields are always fetched and triggered so we itself fetched to ensure predictable resilt
	Optional<UserEntity> findByUsername(String username);
	
	@EntityGraph(attributePaths= {"vendor","cart"}) //vendor and cart even if not required fetched early because OneToOne fields are always fetched and triggered so we itself fetched to ensure predictable resilt
	Optional<UserEntity> findByIdAndUsername(Long id,String username);
	
	@Modifying
	@Transactional
	@Query("DELETE FROM CartEntity c "
			+ "WHERE c.user.id = :userId ")
	int deleteCart(@Param("userId") Long userId);
	
	@Modifying
	@Transactional
	@Query("DELETE FROM OrderEntity o "
			+ "WHERE o.user.id = :userId ")
	int deleteOrders(@Param("userId") Long userId);

	@Modifying
	@Transactional
	@Query("UPDATE UserEntity u "
			+ "SET u.role = :role "
			+ "WHERE u.id = :userId ")
	int updateRole(@Param("userId") Long userId ,@Param("role") String role);

	@Modifying
	@Transactional
	@Query("DELETE UserEntity u "
			+ "WHERE u.id = :userId ")
	int deleteByIdOptimized(@Param("userId") Long userId); //solved 3 fetches since two OneToOne is fetched because they are not true lazy and always fetched if entity has OneToOne(mappedBy="")

	
}
