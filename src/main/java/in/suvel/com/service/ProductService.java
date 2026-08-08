package in.suvel.com.service;

import java.util.List;

import in.suvel.com.dto.ProductCatagoryDto;
import in.suvel.com.dto.ProductDTO;

public interface ProductService {


	public List<ProductCatagoryDto> findAllCatagories();
	
	public List<ProductDTO> findAllProductsByCatagoryId(long catagoryId);
	
	
	public ProductDTO findProductById(long productId);
	
	public List<ProductDTO> findProductByName(String productName);
	
	
	
	

}
