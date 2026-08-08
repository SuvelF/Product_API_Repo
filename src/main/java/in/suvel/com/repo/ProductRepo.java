package in.suvel.com.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.suvel.com.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {

	
	// select * from product where catagory_id = :catagoryId
	// JPA will automatically generate the query based on the method name
	
	public List<Product> findByProductCatagoryId(long catagoryId);
	
	
	
	//Select * from product where name like '%:name%'
	
	public List<Product> findByNameContaining(String productName);
}
