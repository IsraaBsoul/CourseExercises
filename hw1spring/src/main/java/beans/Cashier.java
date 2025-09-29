package beans;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class Cashier {
	
    @PostConstruct
    public void init() {
        System.out.println("Cashier is ready..");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Cashier is closing...");
    }

    public void payment() {
        System.out.println("processing payment ..");
    }

}
