package org.practice.IOC.looseCoupling;

public class WebServiceDataProvider implements UserDataProvider {

    @Override
    public String getUserDetails() {
        return "Fetching Data From Web Service";
    }
}
