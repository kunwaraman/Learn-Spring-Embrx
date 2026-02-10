package org.practice.SetterInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationSI.xml");
        Car myCar = (Car) context.getBean("myCar");
        myCar.displayDetails();

    }
}
