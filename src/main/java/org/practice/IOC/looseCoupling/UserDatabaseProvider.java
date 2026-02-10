package org.practice.IOC.looseCoupling;

public class UserDatabaseProvider implements UserDataProvider {

    public String getUserDetails(){
        return "user Details from databases";
    }

}
