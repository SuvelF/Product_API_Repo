package in.suvel.com.response;

import lombok.Data;

@Data
public class ApiResponse <T> {

	// T Means generic type, it can be any type of object, like String, Integer, List, etc.
	
	
	private String message;
	
	private Integer status;
	
	private T data;
	
	
}
