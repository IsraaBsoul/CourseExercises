package beans;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class CustomProcessor implements BeanPostProcessor{
	
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
    	if (bean instanceof Customer) 
    	{
    		System.out.println("Bean " + beanName + " has been initialized");
    	}
        
        return bean;
    }

}

