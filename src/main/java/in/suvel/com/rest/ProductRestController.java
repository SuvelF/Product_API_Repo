package in.suvel.com.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import in.suvel.com.dto.ProductCatagoryDto;
import in.suvel.com.dto.ProductDTO;
import in.suvel.com.response.ApiResponse;
import in.suvel.com.service.ProductService;

@RestController
public class ProductRestController {

	@Autowired
	private ProductService productService;
	
	
	@GetMapping("/catagories")
	public ResponseEntity<ApiResponse<List<ProductCatagoryDto>>> productCatagories(){
		
		ApiResponse<List<ProductCatagoryDto>> response = new ApiResponse<>();
		
		List<ProductCatagoryDto> allCatagories = productService.findAllCatagories();
		
		if(!allCatagories.isEmpty()) {
			
			
			response.setStatus(200);
			response.setMessage("All Catagories Fetched Successfully");
			response.setData(allCatagories); // actual payload
			
			return new ResponseEntity<>(response, HttpStatus.OK);
			
		}
		
		else {
			response.setStatus(500);
			response.setMessage("No Catagories Found");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	
	@GetMapping("/products/{catagoryId}")
	public ResponseEntity<ApiResponse<List<ProductDTO>>> products(@PathVariable Long catagoryId) {
		
		ApiResponse<List<ProductDTO>> response = new ApiResponse<>();
		
		List<ProductDTO> products =productService.findAllProductsByCatagoryId(catagoryId);
		
		
		if(!products.isEmpty()) {
			
			response.setStatus(200);
			response.setMessage("All Products Fetched Successfully");
			response.setData(products); // actual payload
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			response.setStatus(500);
			response.setMessage("No Product Found");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
	}
	
	@GetMapping("/products/{name}")
	public ResponseEntity<ApiResponse<List<ProductDTO>>> products(@PathVariable String name) {
		
		ApiResponse<List<ProductDTO>> response = new ApiResponse<>();
		
		List<ProductDTO> products =productService.findProductByName(name);
		
		
		if(!products.isEmpty()) {
			
			response.setStatus(200);
			response.setMessage("Product Fetched Successfully");
			response.setData(products); // actual payload
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			response.setStatus(500);
			response.setMessage("No Product Found");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
	}
	
	
	@GetMapping("/products/{id}")
	public ResponseEntity<ApiResponse<ProductDTO>> product(@PathVariable Long productId) {
		
		ApiResponse<ProductDTO> response = new ApiResponse<>();
		
		ProductDTO product =productService.findProductById(productId);
		
		
		if(product!=null) {
			
			response.setStatus(200);
			response.setMessage("Product Fetched Successfully");
			response.setData(product); // actual payload
			
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			response.setStatus(500);
			response.setMessage("No Product Found");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
	}
	
}
