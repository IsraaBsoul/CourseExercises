package com.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import com.example.model.Customer;

@Configuration
@EnableAspectJAutoProxy
@ComponentScan({"com.example"}) 
public class SpringMain {
	
	public static void main(String[] args) { 
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringMain.class);
		Customer customer = context.getBean(Customer.class);
		customer.addCustomerReturnValue(); 
		try {
			customer.addCustomerThrowException();
		} catch (Exception e) {
//			e.printStackTrace();
		} 
		customer.addCustomerAround("Hello John"); 
		
		context.close();
	}
	

}
