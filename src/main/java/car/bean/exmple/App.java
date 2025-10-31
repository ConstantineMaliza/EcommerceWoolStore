package car.bean.exmple;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("static/applicationBeanContext.xml");

        MyBean myBean = (MyBean) context.getBean("myBean");
        myBean.setUserName("John");
        myBean.ShowUserName();
        System.out.println(myBean);
    }
}
