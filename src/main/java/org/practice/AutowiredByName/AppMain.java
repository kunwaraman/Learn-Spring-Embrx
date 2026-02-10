package org.practice.AutowiredByName;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("autowiredByName.xml");
        Car myCar = (Car) context.getBean("myCar");
        myCar.displayDetails();

    }
}
