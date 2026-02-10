package org.practice.looseCoupling;

public class LooseCouplingMain {
    public static void main(String[] args) {
        UserDataProvider dataProvider = new UserDatabaseProvider();
        UserManager userManagerWithDB = new UserManager(dataProvider);
        System.out.println(userManagerWithDB.getUserInfo());

        UserDataProvider webServiceProvider = new WebServiceDataProvider();
        UserManager userManagerWithWS = new UserManager(webServiceProvider);
        System.out.println(userManagerWithWS.getUserInfo());

        UserDataProvider newDataBaseProvider = new NewDataBaseProvider();
        UserManager userManagerWithNewDB = new UserManager(newDataBaseProvider);
        System.out.println(userManagerWithNewDB.getUserInfo());





    }
}
