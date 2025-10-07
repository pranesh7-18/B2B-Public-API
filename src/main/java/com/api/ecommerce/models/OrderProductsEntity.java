package com.api.ecommerce.models;

import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name="order_products")
@Check(constraints="quantity>0")
public class OrderProductsEntity {

	@EmbeddedId
	private OrderProductId id;
	
	@ManyToOne(fetch = FetchType.LAZY,optional=false)
	@MapsId("orderId")
	@JoinColumn(name = "order_id",nullable=false)
	@OnDelete(action=OnDeleteAction.CASCADE)
	private OrderEntity order;
	
	@ManyToOne(fetch = FetchType.LAZY,optional=false)
	@MapsId("productId")
	@JoinColumn(name = "product_id",nullable=false)
	@OnDelete(action=OnDeleteAction.CASCADE)
	private ProductEntity product;
	
	@Column(nullable=false)
	private Integer quantity;

	public OrderProductsEntity() {
		super();
	}

	public OrderProductsEntity(OrderProductId id, OrderEntity order, ProductEntity product, Integer quantity) {
		super();
		this.id = id;
		this.order = order;
		this.product = product;
		this.quantity = quantity;
	}

	public OrderProductId getId() {
		return id;
	}

	public void setId(OrderProductId id) {
		this.id = id;
	}

	public OrderEntity getOrder() {
		return order;
	}

	public void setOrder(OrderEntity order) {
		this.order = order;
	}

	public ProductEntity getProduct() {
		return product;
	}

	public void setProduct(ProductEntity product) {
		this.product = product;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

}
