package in.suvel.com.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import in.suvel.com.dto.ProductCatagoryDto;
import in.suvel.com.dto.ProductDTO;
import in.suvel.com.mapper.ProductCatagoryMapper;
import in.suvel.com.mapper.ProductMapper;
import in.suvel.com.repo.ProductCatagoryRepo;
import in.suvel.com.repo.ProductRepo;

public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepo productRepository;
	
	
	@Autowired
	private ProductCatagoryRepo productCatagoryRepository;
	
	
	
	@Override
	public List<ProductCatagoryDto> findAllCatagories() {
		
//		List<ProductCatagoryDto> dtoList = new ArrayList<>();
//		  
//		  List<ProductCatagory> catagories = productCatagoryRepository.findAll();
//		  
//		  for(ProductCatagory catagory : catagories) {
//			  
//			  ProductCatagoryDto dto = ProductCatagoryMapper.convertToDTO(catagory);
//			  dtoList.add(dto);
//		  }

// Using Java Streams to convert the list of entities to DTOs
		
		List<ProductCatagoryDto> dtoList = productCatagoryRepository.findAll()
		        .stream()
		        .map(ProductCatagoryMapper::convertToDTO)
		        .toList();
		
		return dtoList;
	}

	@Override
	public List<ProductDTO> findAllProductsByCatagoryId(long catagoryId) {
		
	return	productRepository.findByProductCatagoryId(catagoryId)
		.stream()
		.map(ProductMapper::convertToDTO)
		.collect(Collectors.toList());
		
	}

	@Override
	public ProductDTO findProductById(long productId) {
		// TODO Auto-generated method stub
	
	/*	
		Optional<Product> byId = productRepository.findById(productId);
		
		if(byId.isPresent()) {
			
			Product product = byId.get();
			ProductDTO dto = ProductMapper.convertToDTO(product);
			return dto;
		}
		
		return null;
	}
*/
		
		return productRepository.findById(productId)
				.map(ProductMapper::convertToDTO)
				.orElse(null);
		
	}
		
	@Override
	public List<ProductDTO> findProductByName(String productName) {
		
		
		return productRepository.findByNameContaining(productName)
				.stream()
				.map(ProductMapper::convertToDTO)
				.collect(Collectors.toList());
	}

	
	
	
}
