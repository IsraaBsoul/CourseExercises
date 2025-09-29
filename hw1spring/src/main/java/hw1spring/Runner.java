package hw1spring;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import beans.Barista;
import beans.Cashier;
import beans.Customer;
import config.Config;

public class Runner {
	
public static void main(String[] args) {
		
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(Config.class);
		Barista barista = ctx.getBean(Barista.class);
		barista.Serve();
        Customer customer1 = ctx.getBean(Customer.class); 
        Customer customer2 = ctx.getBean(Customer.class); 
        
        Cashier cashier = ctx.getBean(Cashier.class);
        cashier.payment();
		
		ctx.close();

}
}

