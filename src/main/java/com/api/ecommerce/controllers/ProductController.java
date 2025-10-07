package com.api.ecommerce.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.api.ecommerce.dtos.ProductDTO;
import com.api.ecommerce.dtos.ResponseProductDTO;
import com.api.ecommerce.security.CurrentUserInformation;
import com.api.ecommerce.services.ProductService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	private final ProductService productService;
	
	@Autowired
	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}
	
/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															COMMON ENDPOINTS
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	
	@GetMapping("/{productId}")
	public ResponseEntity<ResponseProductDTO> getProductById(@PathVariable Long productId)
	{
		return ResponseEntity.ok(productService.getProductById(productId));
	}
	
	@GetMapping
	public ResponseEntity<List<ResponseProductDTO>> getAllProducts(
											@RequestParam(required=false,defaultValue="0")
											@PositiveOrZero(message="Page must be greater than or equal to 0")
											int page,
											@RequestParam(required=false,defaultValue="20")
											@PositiveOrZero(message="Size of Page must be greater than or equal to 0")
											@Max(value=50,message="Size of page must be less than or equal to 50")
											int size,
											@RequestParam(required=false,defaultValue="createdAt")
											String column,
											@RequestParam(required=false,defaultValue="DESC")
											Direction direction
											)
	{
		Pageable pageable = PageRequest.of(page, size, direction, column);
		List<ResponseProductDTO> productList = productService.getAllProducts(pageable);
		return ResponseEntity.ok(productList);
	}
	
	
	@GetMapping("/search")
	public ResponseEntity<List<ResponseProductDTO>> getProductsByCategory(
																		  @RequestParam(required=false) 
																		  String title,
																		  @RequestParam(required=false) 
																		  String category,
																		  @RequestParam(required=false) 
																		  @PositiveOrZero(message="minPrice must be greater than or equal to 0")
																		  Double minPrice,
																		  @RequestParam(required=false) 
																		  @Positive(message="maxPrice must be greater than 0")
																		  Double maxPrice,
																		  @RequestParam(required=false)
																		  String company,
																		  @RequestParam(required=false,defaultValue="0")
																		  @PositiveOrZero(message="Page must be greater than or equal to 0")
																		  int page,
																		  @RequestParam(required=false,defaultValue="20")
																		  @PositiveOrZero(message="Size of Page must be greater than or equal to 0")
																		  @Max(value=50,message="Size of page must be less than or equal to 50")
																		  int size,
																		  @RequestParam(required=false,defaultValue="createdAt")
																		  String column,
																		  @RequestParam(required=false,defaultValue="DESC")
																		  Direction direction
																		  )
	{
		Pageable pageable = PageRequest.of(page, size, direction, column);
		List<ResponseProductDTO> productDTOList = productService.searchProduct(title,category,minPrice,maxPrice,company,pageable);
		return ResponseEntity.ok(productDTOList);
	}
	
	
/*
---------------------------------------------------------------------------------------------------------------------------------------------------
													 VENDOR ONLY ENDPOINTS
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	@PreAuthorize("hasRole('VENDOR')")
	@PostMapping("/create")
	public ResponseEntity<ResponseProductDTO> createProduct(@RequestBody @Valid ProductDTO productDTO)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ResponseProductDTO createdProduct = productService.createProduct(userInfo.getId(),productDTO);
		URI location = URI.create("/api/products/"+createdProduct.getId());
		return ResponseEntity.created(location).body(createdProduct);
	}
	
	@PreAuthorize("hasRole('VENDOR')")
	@PostMapping("/createall")
	public ResponseEntity<List<ResponseProductDTO>> createAllProducts(@RequestBody @NotEmpty(message="List must not be empty") 
																		List<@Valid ProductDTO> productDTOList)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ResponseProductDTO> createdProducts = productService.createAllProducts(userInfo.getId(),productDTOList);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdProducts);
	}
	
	@PreAuthorize("hasRole('VENDOR')")
	@PutMapping("/{productId}")
	public ResponseEntity<ResponseProductDTO> replaceProduct(@PathVariable Long productId,@RequestBody @Valid ProductDTO productDTO)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ResponseProductDTO updatedProduct = productService.replaceProduct(userInfo.getId(), productId, productDTO);
		return ResponseEntity.ok(updatedProduct);
	}
	
	@PreAuthorize("hasRole('VENDOR')")
	@PatchMapping("/{productId}")
	public ResponseEntity<ResponseProductDTO> updateProduct(@PathVariable Long productId,@RequestBody ProductDTO productDTO)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ResponseProductDTO updatedProduct = productService.updateProduct(userInfo.getId(), productId, productDTO);
		return ResponseEntity.ok(updatedProduct);
	}
	
	@PreAuthorize("hasRole('VENDOR')")
	@DeleteMapping("/{productId}")
	public ResponseEntity<?> deleteProduct(@PathVariable Long productId)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		productService.deleteProduct(userInfo.getId(),productId);
		return ResponseEntity.noContent().build();
	}
}
