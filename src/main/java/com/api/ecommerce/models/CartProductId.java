package com.api.ecommerce.models;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public class CartProductId implements Serializable{

	private static final long serialVersionUID = -8526160716338601973L;
	
	private Long cartId;
	private Long productId;
	
	public CartProductId() {
		super();
	}

	public CartProductId(Long cartId, Long productId) {
		super();
		this.cartId = cartId;
		this.productId = productId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cartId, productId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CartProductId other = (CartProductId) obj;
		return Objects.equals(cartId, other.cartId) && Objects.equals(productId, other.productId);
	}

	public Long getCartId() {
		return cartId;
	}

	public void setCartId(Long cartId) {
		this.cartId = cartId;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

}
