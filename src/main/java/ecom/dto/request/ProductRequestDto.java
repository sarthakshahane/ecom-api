package ecom.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductRequestDto {

	@NotBlank(message="name cannot be blank")
	private String name;
	private String description;
	@Min(value=1,message="price must be grater than 0")
	private Double price;
	@Min(value=1,message="quantity must be atleast zero ")
	private Long quantity;
}
