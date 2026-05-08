package ecom.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import ecom.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
	
	public Optional<Product> findByNameAndPrice(String name,Double price);
	//select * from products where name='' and price ='';
	
	@Query("Select p from Product p ORDER BY p.createdAt DESC LIMIT 1")
	public Product  getLatestProduct();
	//find top by order by created at desc()
	
	@Query("Select p from Product p "+ "where "+" Lower(p.name) LIKE " + "LOWER (CONCAT('%',:keyword,'%'))" )
	public List<Product> serchProductByName(String keyword);
	//find by name containing ignore cases

	
}
