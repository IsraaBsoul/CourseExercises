package beans;
import javax.annotation.PostConstruct;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Customer {
	
	@PostConstruct 
	public void init(){
		 System.out.println(" Customer is loaded..."); 
		 }

}
