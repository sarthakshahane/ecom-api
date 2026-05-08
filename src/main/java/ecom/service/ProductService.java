package ecom.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import ecom.dto.request.ProductRequestDto;
import ecom.dto.request.UpdatePriceDto;
import ecom.dto.responce.ProductResponseDto;

public interface ProductService {

	public ProductResponseDto getById(Long id);

	public List<ProductResponseDto> getAll();
	
	public ProductResponseDto getByNameAndPrice(String name ,Double price);
	
	public ProductResponseDto getLatest();
	
	public List<ProductResponseDto> searchProduct(String Keyword);
	
	public Page<ProductResponseDto> getProducts(Pageable p);

	public ProductResponseDto addProduct(ProductRequestDto dto);

	public ProductResponseDto updateProduct (Long id,ProductRequestDto dto);

	public ProductResponseDto updatePrice(Long id,UpdatePriceDto dto);

	public void DeleteProduct(Long id);
	
	
	
	


}
