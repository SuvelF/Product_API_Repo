package in.suvel.com.dto;

import java.math.BigDecimal;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProductDTO {

	
    private long productId;
	
	private String productName;
	
	private String productDescription;
	
	private String title;
	
	private BigDecimal unitPrice;
	
	
	private String imageUrl;
	
	private boolean active;
	
	private int unitsInStock;
	
	private Date dateCreated;
	
	private Date lastUpdated;
}
