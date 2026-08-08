package in.suvel.com.mapper;

import org.modelmapper.ModelMapper;

import in.suvel.com.dto.ProductDTO;
import in.suvel.com.entity.Product;

public class ProductMapper {

	
	public static final ModelMapper modelMapper =new ModelMapper();
	
	public static ProductDTO convertToDTO(Product entity) {
		
		return modelMapper.map(entity, ProductDTO.class);
	}
	
	
	public static Product covertToEntity(ProductDTO dto) {
		return modelMapper.map(dto, Product.class);
	}
}
