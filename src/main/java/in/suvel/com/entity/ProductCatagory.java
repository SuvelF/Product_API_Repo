package in.suvel.com.entity;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;



@Entity
@Table(name = "product_catagory")
@Setter
@Getter
public class ProductCatagory {

	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long catagoryId;
	
	private String catagoryName;
	
	
	@OneToMany(mappedBy = "productCatagory" , cascade = jakarta.persistence.CascadeType.ALL)
	private Set<Product> products;
}
