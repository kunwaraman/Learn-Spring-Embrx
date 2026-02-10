package org.practice.AutoWiredAnnotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context =  new AnnotationConfigApplicationContext(AppConfig.class);
        Employee employee = context.getBean("employee", Employee.class);





        Manager manager = context.getBean("manager",Manager.class);
        System.out.println(manager.toString());




    }
}
