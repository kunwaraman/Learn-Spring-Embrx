package org.practice.ContructorInjection;

public class Car {

    private Specification specification;

    public Car(Specification specification) {
        this.specification = specification;
    }

    public void displayDetails(){
        System.out.println("car details :" + specification.toString());
    }
}
