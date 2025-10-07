package com.api.ecommerce.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.api.ecommerce.dtos.ProductDTO;
import com.api.ecommerce.dtos.ResponseProductDTO;
import com.api.ecommerce.exceptions.ResourceConflictException;
import com.api.ecommerce.exceptions.ResourceNotFoundException;
import com.api.ecommerce.models.ProductEntity;
import com.api.ecommerce.models.VendorEntity;
import com.api.ecommerce.repositories.ProductRepository;
import com.api.ecommerce.repositories.ProductSpecificationExecutorRepository;
import com.api.ecommerce.repositories.VendorRepository;
import com.api.ecommerce.specifications.ProductSpecification;
import com.api.ecommerce.utils.ProductMapperUtil;


@Service
public class ProductService {
	
	private final ProductRepository productRepository;
	private final VendorRepository vendorRepository;
	private final ProductSpecificationExecutorRepository productSpecificationExecutorRepository;
	
	@Autowired
	public ProductService(ProductRepository productRepository, VendorRepository vendorRepository, ProductSpecificationExecutorRepository productSpecificationExecutorRepository) {
		super();
		this.vendorRepository = vendorRepository;
		this.productRepository = productRepository;
		this.productSpecificationExecutorRepository = productSpecificationExecutorRepository;
	}
/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															COMMON SERVICES
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	
	public ResponseProductDTO getProductById(Long productId)
	{
		ProductEntity productEntity = productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product with id "+productId+" does not exist"));
		ResponseProductDTO responseProductDTO = ProductMapperUtil.toDTO(productEntity);
		return responseProductDTO;
	}

/*
---------------------------------------------------------------------------------------------------------------------------------------------------
															USER ONLY SERVICES
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	public List<ResponseProductDTO> getAllProducts(Pageable pageable)
	{
		Page<ProductEntity> pageList = productRepository.findAll(pageable);
		List<ProductEntity> productEntityList = pageList.getContent();
		List<ResponseProductDTO> responseProductDTOList = ProductMapperUtil.toDTO(productEntityList);
		return responseProductDTOList;
	}
	
	
	public List<ResponseProductDTO> searchProduct(String title, String category,  Double minPrice,  Double maxPrice, String company, Pageable pageable)
	{
		ProductSpecification productSpecification = new ProductSpecification(title,category,minPrice,maxPrice,company);
		Page<ProductEntity> pageList = productSpecificationExecutorRepository.findAll(productSpecification,pageable);
		List<ProductEntity> productList = pageList.getContent();
		List<ResponseProductDTO> responseProductDTOList = ProductMapperUtil.toDTO(productList);
		return responseProductDTOList;
	}

/*
---------------------------------------------------------------------------------------------------------------------------------------------------
													 	VENDOR ONLY SERVICES
---------------------------------------------------------------------------------------------------------------------------------------------------
*/
	
	public ResponseProductDTO createProduct(Long userId,ProductDTO productDTO)
	{
		VendorEntity vendor = vendorRepository.findByUserId(userId).orElseThrow(()->new ResourceConflictException("The user is not a valid vendor"));
		
		ProductEntity productEntity = ProductMapperUtil.toEntity(productDTO,vendor);
		ProductEntity createdProduct = productRepository.save(productEntity);
		ResponseProductDTO responseProductDTO = ProductMapperUtil.toDTO(createdProduct);
		return responseProductDTO;
	}
	
	public List<ResponseProductDTO> createAllProducts(Long userId ,List<ProductDTO> productDTOList)
	{
		VendorEntity vendor = vendorRepository.findByUserId(userId).orElseThrow(()->new ResourceConflictException("The user is not a valid vendor"));
		
		List<ProductEntity> productList = ProductMapperUtil.toEntity(productDTOList,vendor);
		List<ProductEntity> createdProductsList = productRepository.saveAll(productList);
		List<ResponseProductDTO> responseProductDTOList = ProductMapperUtil.toDTO(createdProductsList);
		return responseProductDTOList;
	}
	
	public ResponseProductDTO replaceProduct(Long userId , Long productId ,ProductDTO productDTO)
	{
		ProductEntity productEntity = productRepository.findByIdAndVendorUserId(productId, userId)
													   .orElseThrow(()->new ResourceNotFoundException("The product does not exist or the request may be from non-owner of product"));
		
		productEntity.setTitle(productDTO.getTitle());
		productEntity.setPrice(productDTO.getPrice());
		productEntity.setDescription(productDTO.getDescription());
		productEntity.setCategory(productDTO.getCategory());
		productEntity.setImage(productDTO.getImage());
		
		ProductEntity updatedProduct = productRepository.save(productEntity);
		ResponseProductDTO responseProductDTO = ProductMapperUtil.toDTO(updatedProduct);
		
		return responseProductDTO;
	}
	
	public ResponseProductDTO updateProduct(Long userId , Long productId ,ProductDTO productDTO)
	{
		ProductEntity productEntity = productRepository.findByIdAndVendorUserId(productId, userId)
													   .orElseThrow(()->new ResourceNotFoundException("The product does not exist or the request may be from non-owner of product"));
		
		if(productDTO.getTitle()!=null && !productDTO.getTitle().isBlank())productEntity.setTitle(productDTO.getTitle());
		if(productDTO.getPrice()!=null && productDTO.getPrice()>=0)productEntity.setPrice(productDTO.getPrice());
		if(productDTO.getDescription()!=null && !productDTO.getDescription().isBlank())productEntity.setDescription(productDTO.getDescription());
		if(productDTO.getCategory()!=null && !productDTO.getCategory().isBlank())productEntity.setCategory(productDTO.getCategory());
		if(productDTO.getImage()!=null && !productDTO.getImage().isBlank())productEntity.setImage(productDTO.getImage());
		
		ProductEntity updatedProduct = productRepository.save(productEntity);
		ResponseProductDTO responseProductDTO = ProductMapperUtil.toDTO(updatedProduct);
		
		return responseProductDTO;
	}
	
	public void deleteProduct(Long userId , Long productId)
	{
		int rowsAffected = productRepository.deleteByIdAndVendorUserId(productId, userId);
		if(rowsAffected==0) throw new ResourceNotFoundException("The product does not exist or the request may be from non-owner of product");
	}
}
