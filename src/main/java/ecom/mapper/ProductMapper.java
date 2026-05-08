package ecom.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ecom.dto.request.ProductRequestDto;
import ecom.dto.responce.ProductResponseDto;
import ecom.entity.Product;

@Component
public class ProductMapper
{
	@Autowired
	private ModelMapper mapper;

	public ProductResponseDto toDto(Product product) {
		return mapper.map(product, ProductResponseDto.class);
	}

	public Product toEntity(ProductRequestDto dto) {
		return mapper.map(dto, Product.class);
	}

	public void map(ProductRequestDto dto,Product p) {
		mapper.map(dto, p);
	}


}
