package beans;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")

public class Machine {
	@PostConstruct
	public void init(){
		System.out.println(" Coffee machine is loaded...");
	}
	
	@PreDestroy
	public void destroy(){
		System.out.println(" Coffee machine is going down...");
	}

	public String prepare() {
		return "The machine is preparing the coffee ! ";
	}

}
