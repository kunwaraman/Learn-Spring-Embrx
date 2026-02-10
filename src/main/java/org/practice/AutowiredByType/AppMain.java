package org.practice.AutowiredByType;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("autowiredByType.xml");
        Car myCar = (Car) context.getBean("myCar");
        myCar.displayDetails();

    }
}
