package ecom.dto.responce;
import lombok.Data;

@Data
public class ProductResponseDto {

	private Long id;

	private String name;
	private String description;
	private Double price;
	private Long quantity;
}
