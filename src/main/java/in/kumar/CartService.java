package in.kumar;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@Scope("prototype")
class CartService implements BeanNameAware, ApplicationContextAware /*, DisposableBean /*implements InitializingBean */ {

    Map<Integer,String>mp;

    public CartService() {
        mp=new HashMap<>();
        System.out.println("Cartservice Constructor Called");
    }

    //Aware Interface
    @Override
    public void setBeanName(String name) {
        System.out.println("Bean name is: "+ name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application context is :"+ applicationContext);
    }
    //Initializing Callback
    @PostConstruct
    public void start2(){
        System.out.println("Bean is Ready");
        mp.put(1,"Aditya");
        mp.put(2,"Rohit");
    }

//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Bean is Ready");
//        mp.put(1,"Aditya");
//        mp.put(2,"Rohit");
//    }

//    public void start(){
//        System.out.println("Bean is Ready");
//        mp.put(1,"Aditya");
//        mp.put(2,"Rohit");
//    }

    //Bean is ready to use
    public void addToCart(){
        System.out.println("Added to cart");
    }

    public String getValue(int key){
        return mp.get(key);
    }

    //Destruction Callback
//    @Override
//    public void destroy() throws Exception {
//        mp.clear();
//        System.out.println("Bean is Destroy");
//    }

//    public void stop(){
//        mp.clear();
//        System.out.println("Bean is Destroy");
//    }
    @PreDestroy
    public void stop2(){
        mp.clear();
        System.out.println("Bean is Destroy");
    }




}
