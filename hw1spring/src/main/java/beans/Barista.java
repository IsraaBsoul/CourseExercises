package beans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class Barista {
	
	@Autowired
    private Machine coffeeMachine;
	
	public void Serve() {
		System.out.println("The bariste will serve u a coffee !"+coffeeMachine.prepare());
		}

}
