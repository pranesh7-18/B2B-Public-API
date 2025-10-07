package com.api.ecommerce.controllers;

import java.util.List;
import java.util.Map;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.api.ecommerce.dtos.RequestVendorDTO;
import com.api.ecommerce.dtos.ResponseProductDTO;
import com.api.ecommerce.dtos.VendorDTO;
import com.api.ecommerce.security.CurrentUserInformation;
import com.api.ecommerce.services.VendorService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/vendors")
public class VendorController {
	
	private final VendorService vendorService;

	@Autowired
	public VendorController(VendorService vendorService) {
		super();
		this.vendorService = vendorService;
	}
/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															USER ONLY ENDPOINTS
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	
	
	@PreAuthorize("hasRole('USER')")
	@PostMapping("/register")
	public ResponseEntity<VendorDTO> registerAsVendor(@RequestBody @Valid RequestVendorDTO vendorDetails)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String company = vendorDetails.getCompany();
		VendorDTO vendorDTO = vendorService.registerAsVendor(userInfo.getId(), company);
		return ResponseEntity.status(HttpStatus.CREATED).body(vendorDTO);
	}
	
	

/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															VENDOR ONLY ENDPOINTS
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	
	
	@PreAuthorize("hasRole('VENDOR')")
	@GetMapping("/products")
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
		Pageable pageable = PageRequest.of(page, size,direction,column);
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ResponseProductDTO> products = vendorService.getAllProducts(userInfo.getId(),pageable);
		return ResponseEntity.ok(products);
	}
	
	@PreAuthorize("hasRole('VENDOR')")
	@GetMapping("/products/{productId}")
	public ResponseEntity<ResponseProductDTO> getProductById(@PathVariable Long productId)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ResponseProductDTO products = vendorService.getProductById(userInfo.getId(),productId);
		return ResponseEntity.ok(products);
	}
	
	@PreAuthorize("hasRole('VENDOR')")
	@PatchMapping
	public ResponseEntity<Map<String, String>> editCompanyName(@RequestParam(required=true) @NotBlank(message="Company must not be null or empty") String company)
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String companyName = vendorService.editCompanyName(userInfo.getId(), company);
		return ResponseEntity.ok(Map.of("company",companyName));
	}
	@PreAuthorize("hasRole('VENDOR')")
	@DeleteMapping("/delete")
	public ResponseEntity<?> deleteVendor()
	{
		CurrentUserInformation userInfo = (CurrentUserInformation) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		vendorService.deleteVendor(userInfo.getId());
		return ResponseEntity.noContent().build();
	}

}
