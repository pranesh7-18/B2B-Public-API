package com.api.ecommerce.models;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.Check;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import io.jsonwebtoken.lang.Collections;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="products")
@Check(constraints="price>=0")
public class ProductEntity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false,unique=true)
	private String title;
	
	@Column(nullable=false)
	private Double price;
	
	@Column(nullable=false,length=255)
	private String description;
	
	@Column(nullable=false,length=20)
	private String category;
	
	@Column(nullable=false)
	private String image;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="vendor_id")
	@OnDelete(action=OnDeleteAction.CASCADE)
	private VendorEntity vendor;
	
	@OneToMany(mappedBy="product",cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	private List<CartProductsEntity> cartProducts;
	
	@OneToMany(mappedBy="product",cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	private List<OrderProductsEntity> orderProducts;
	
	@CreationTimestamp
	@Column(updatable = false,name="created_at")
	private LocalDateTime createdAt;

	@UpdateTimestamp
	@Column(name="updated_at")
	private LocalDateTime updatedAt;

	public ProductEntity() {
		super();
	}

	public ProductEntity(String title, Double price, String description, String category, String image ,VendorEntity vendor) {
		super();
		this.title = title;
		this.price = price;
		this.description = description;
		this.category = category;
		this.image = image;
		this.vendor = vendor;
		this.cartProducts = Collections.emptyList();
		this.orderProducts = Collections.emptyList();
	}

	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public List<CartProductsEntity> getCartProducts() {
		return cartProducts;
	}

	public void setCartProducts(List<CartProductsEntity> cartProducts) {
		this.cartProducts = cartProducts;
	}

	public VendorEntity getVendor() {
		return vendor;
	}

	public void setVendor(VendorEntity vendor) {
		this.vendor = vendor;
	}

	public List<OrderProductsEntity> getOrderProducts() {
		return orderProducts;
	}

	public void setOrderProducts(List<OrderProductsEntity> orderProducts) {
		this.orderProducts = orderProducts;
	}
	
}
