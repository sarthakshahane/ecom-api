package ecom.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import ecom.dto.request.ProductRequestDto;
import ecom.dto.request.UpdatePriceDto;
import ecom.dto.responce.ProductResponseDto;
import ecom.entity.Product;
import ecom.exception.NotFoundException;
import ecom.mapper.ProductMapper;
import ecom.repository.ProductRepository;
import ecom.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	private ProductRepository productRepository;
	private ProductMapper mapper;


	public ProductServiceImpl(ProductRepository productRepository,ProductMapper mapper) {
		this.productRepository=productRepository;
		this.mapper=mapper;
	}
	@Override
	public ProductResponseDto getById(Long id) {
		// TODO Auto-generated method stub
		Product p = productRepository.findById(id).orElseThrow(
				()->new NotFoundException("product not found"));
		return mapper.toDto(p);
	}

	@Override
	public List<ProductResponseDto> getAll() {
		// TODO Auto-generated method stub

		List<Product> products = productRepository.findAll();

		return products.stream().map(mapper::toDto).collect(Collectors.toList());

	}
	@Override
	public Page<ProductResponseDto> getProducts(Pageable p) {
		
		Page<Product> prods = productRepository.findAll(p);
		
		return prods.map(mapper::toDto);
	}
	
	@Override
	public ProductResponseDto getByNameAndPrice(String name ,Double price) {
		// TODO Auto-generated method stub
		Product p = productRepository.findByNameAndPrice(name, price)
                .orElseThrow(() -> new RuntimeException("product not found"));
        return mapper.toDto(p);
	}
	@Override
	public ProductResponseDto getLatest() {
		// TODO Auto-generated method stub
		Product p=productRepository.getLatestProduct();
		return mapper.toDto(p);
	}
	@Override
	public List<ProductResponseDto> searchProduct(String Keyword) {
		// TODO Auto-generated method stub
		List<Product> products=productRepository.serchProductByName(Keyword);
		return products.stream().map(mapper::toDto).collect(Collectors.toList());
	}

	@Override
	public ProductResponseDto addProduct(ProductRequestDto dto) {
		// TODO Auto-generated method stub

		Product prod = mapper.toEntity(dto);

		Product saved = productRepository.save(prod);

		return mapper.toDto(saved);
	}

	@Override
	public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {
		// TODO Auto-generated method stub
		Product p = productRepository.findById(id).orElseThrow(
				()->new RuntimeException("product not found"));

		mapper.map(dto, p);

		Product saved = productRepository.save(p);
		return mapper.toDto(saved);
	}

	@Override
	public ProductResponseDto updatePrice(Long id, UpdatePriceDto dto) {
		// TODO Auto-generated method stub

		Product p = productRepository.findById(id).orElseThrow(
				()->new RuntimeException("product not found"));

		p.setPrice(dto.getPrice());

		Product saved = productRepository.save(p);
		return mapper.toDto(saved);
	}

	@Override
	public void DeleteProduct(Long id) {
		// TODO Auto-generated method stub
		productRepository.deleteById(id);

	}
	

}
