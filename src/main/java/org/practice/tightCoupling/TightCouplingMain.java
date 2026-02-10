package org.practice.tightCoupling;

public class TightCouplingMain {
    public static void main(String[] args) {
        UserManager userManager = new UserManager();
        System.out.println(userManager.getUserInfo());
    }


}
