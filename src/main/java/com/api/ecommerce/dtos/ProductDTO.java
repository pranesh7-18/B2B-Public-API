package com.api.ecommerce.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class ProductDTO {
	
	@NotBlank(message="title field is missing or blank")
	private String title;
	
	@NotNull(message="price field is missing")
	@PositiveOrZero(message="price must be greater than or equal to Zero")
	private Double price;
	
	@NotBlank(message="description field is missing or blank")
	@Size(max=255,message="description must not exceed 255 characters")
	private String description;
	
	@NotBlank(message="category field is missing or blank")
	@Size(max=20,message="category must not exceed 20 characters")
	private String category;
	
	@NotBlank(message="image field is missing or blank")
	private String image;
	
	public ProductDTO() {
		super();
	}

	public ProductDTO(
			@NotBlank(message = "title field is missing or blank") String title,
			@NotNull(message = "price field is missing") @PositiveOrZero(message = "price must be greater than or equal to Zero") Double price,
			@NotBlank(message = "description field is missing or blank") @Size(max = 255, message = "description must not exceed 255 characters") String description,
			@NotBlank(message = "category field is missing or blank") @Size(max = 20, message = "category must not exceed 20 characters") String category,
			@NotBlank(message = "image field is missing or blank") String image) {
		super();
		this.title = title;
		this.price = price;
		this.description = description;
		this.category = category;
		this.image = image;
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

}
