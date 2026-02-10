package org.practice.IOC.looseCoupling;

public class NewDataBaseProvider implements UserDataProvider {

    @Override
    public String getUserDetails() {
        return "new database in action";
    }
}
