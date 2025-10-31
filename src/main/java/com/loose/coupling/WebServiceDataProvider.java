package com.loose.coupling;

public class WebServiceDataProvider implements  UserDataProvider{
    @Override
    public String getUserDabase() {
        return "webservice";
    }
}
