package org.practice.IOC.looseCoupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class IocExampleMain {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationIocLooseCouplingExample.xml");
        UserManager userManagerWithDB = (UserManager) context.getBean("userManagerWithUserDataprovider");
        System.out.println(userManagerWithDB.getUserInfo());







//        UserDataProvider dataProvider = new UserDatabaseProvider();
//        UserManager userManagerWithDB = new UserManager(dataProvider);
//        System.out.println(userManagerWithDB.getUserInfo());

        UserDataProvider webServiceProvider = new WebServiceDataProvider();
        UserManager userManagerWithWS = new UserManager(webServiceProvider);
        System.out.println(userManagerWithWS.getUserInfo());

        UserDataProvider newDataBaseProvider = new NewDataBaseProvider();
        UserManager userManagerWithNewDB = new UserManager(newDataBaseProvider);
        System.out.println(userManagerWithNewDB.getUserInfo());





    }
}
