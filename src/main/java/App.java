import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld bean =
                (HelloWorld) applicationContext.getBean("helloworld");
        HelloWorld bean2 =
                (HelloWorld) applicationContext.getBean("helloworld");
         Cat beanCat1 =
                 (Cat) applicationContext.getBean("cat");
         Cat beanCat2 =
                 (Cat) applicationContext.getBean("cat");

         boolean helloEquals = (bean == bean2);
         boolean catEquals = (beanCat1 == beanCat2);


        System.out.println("bean helloworld " +  helloEquals);
        System.out.println("bean cat " + catEquals);
    }
}