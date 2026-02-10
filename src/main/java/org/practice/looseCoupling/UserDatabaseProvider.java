package org.practice.looseCoupling;

public class UserDatabaseProvider implements UserDataProvider {

    public String getUserDetails(){
        return "user Details from databases";
    }

}
