package in.suvel.com.entity;

import java.math.BigDecimal;
import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "product")
@Setter
@Getter
public class Product {
	
	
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
	
	
	@ManyToOne
	@JoinColumn(name = "catagory_id", nullable = false)
	private ProductCatagory productCatagory;
	
	

}
