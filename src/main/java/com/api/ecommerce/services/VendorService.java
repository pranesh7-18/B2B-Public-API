package com.api.ecommerce.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.api.ecommerce.dtos.ResponseProductDTO;
import com.api.ecommerce.dtos.VendorDTO;
import com.api.ecommerce.exceptions.ResourceConflictException;
import com.api.ecommerce.exceptions.ResourceNotFoundException;
import com.api.ecommerce.models.CartEntity;
import com.api.ecommerce.models.ProductEntity;
import com.api.ecommerce.models.UserEntity;
import com.api.ecommerce.models.VendorEntity;
import com.api.ecommerce.repositories.ProductRepository;
import com.api.ecommerce.repositories.UserRepository;
import com.api.ecommerce.repositories.VendorRepository;
import com.api.ecommerce.utils.ProductMapperUtil;
import com.api.ecommerce.utils.VendorMapperUtil;

@Service
public class VendorService {

	private final VendorRepository vendorRepository;
	private final ProductRepository productRepository;
	private final UserRepository userRepository;

	@Autowired
	public VendorService(VendorRepository vendorRepository, UserRepository userRepository, ProductRepository productRepository) {
		super();
		this.vendorRepository = vendorRepository;
		this.productRepository = productRepository;
		this.userRepository = userRepository;
	}
/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															USER ONLY SERVICES
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	
	public VendorDTO registerAsVendor(Long userId,String company)
	{
		UserEntity userEntity = userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User with id "+userId+" does not exist"));
		userRepository.deleteCart(userId); //while changing to vendor cart must be removed since it makes no sense
		userRepository.deleteOrders(userId);//while changing a user to vendor orders,cart is removed since they are not customer anymore
		userRepository.updateRole(userId,"vendor"); //change role to vendor
		
		VendorEntity vendorEntity = vendorRepository.save(new VendorEntity(company,userEntity)); //since they are vendors new vendor is created and cart,orderes are deleted
		VendorDTO vendorDTO = VendorMapperUtil.toDTO(vendorEntity);
		return vendorDTO;
	}
	
/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															VENDOR ONLY SERVICES
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	public String editCompanyName(Long userId,String company)
	{
		int rowsAffected = vendorRepository.editCompanyName(userId,company);
		if(rowsAffected==0) throw new ResourceConflictException("Retry again");
		return company;
	}
	
	public List<ResponseProductDTO> getAllProducts(Long userId, Pageable pageable)
	{
		Page<ProductEntity> pageList = productRepository.findAllByVendorUserId(userId,pageable);
		List<ProductEntity> productList = pageList.getContent();
		List<ResponseProductDTO> productDTOList = ProductMapperUtil.toDTO(productList);
		
		return productDTOList; 
	}
	
	public ResponseProductDTO getProductById(Long userId, Long productId) {
		ProductEntity productEntity = vendorRepository.findProductById(userId,productId)
									.orElseThrow(()->new ResourceNotFoundException("Product not found or request from non-owner of product"));
		ResponseProductDTO productDTO = ProductMapperUtil.toDTO(productEntity);
		return productDTO;
	}
	
	public void deleteVendor(Long userId)
	{
		int rowsAffected = vendorRepository.deleteByUserId(userId);
		if(rowsAffected==0) throw new ResourceNotFoundException("Vendor with userId "+userId+" does not exist");
		
		UserEntity userEntity = userRepository.findByIdOptimized(userId).orElseThrow(()->new ResourceNotFoundException("User with userId "+userId+" does not exist"));
		userEntity.setRole("user");//change role to vendor
		userEntity.setCart(new CartEntity(userEntity));//user must have cart
		
		userRepository.save(userEntity);
	}

}
