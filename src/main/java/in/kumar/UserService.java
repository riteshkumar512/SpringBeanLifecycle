package in.kumar;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

//@Component("userBean")
public class UserService implements BeanNameAware, ApplicationContextAware {
    public UserService() {
        System.out.println("UserService Construcion Called");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean name is: "+ name);
    }
    public String getName(){
        return "userBean2";
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application context is :"+ applicationContext);
    }
}
