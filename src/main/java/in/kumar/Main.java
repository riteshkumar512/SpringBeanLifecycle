package in.kumar;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    public static void main(String[] args) {
        ConfigurableApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);

//        UserService userService=context.getBean(UserService.class);
//        userService.setBeanName("userBeaan5");
//
//        System.out.println(userService.getName());
//        OrderService orderService=context.getBean(OrderService.class);
//        orderService.order();
//
//        AppConfig config=context.getBean(AppConfig.class);
//        config.demo();

        CartService cart=context.getBean(CartService.class);
        System.out.println(cart.getValue(1));

        context.close();

    }
}