package in.suvel.com.mapper;

import org.modelmapper.ModelMapper;

import in.suvel.com.dto.ProductCatagoryDto;
import in.suvel.com.entity.ProductCatagory;

public class ProductCatagoryMapper {
	
	

	public static final ModelMapper modelMapper =new ModelMapper();
	
	public static ProductCatagoryDto convertToDTO(ProductCatagory entity) {
		
		return modelMapper.map(entity, ProductCatagoryDto.class);
	}
	
	
	public static ProductCatagory convertToEntity(ProductCatagoryDto dto) {
		return modelMapper.map(dto, ProductCatagory.class);
	}
	
	
}
