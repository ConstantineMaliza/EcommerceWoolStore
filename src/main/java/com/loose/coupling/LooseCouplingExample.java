package com.loose.coupling;

public class LooseCouplingExample {
    public static void main(String[] args) {


        UserDataProvider userDataProvider = new UserDatabaseProvider();

        UserManager userManager = new UserManager(userDataProvider);
        System.out.println(userManager.getUserInfo());

        UserDataProvider webServiceDataProvider = new WebServiceDataProvider();

        UserManager userManagerWs = new UserManager(webServiceDataProvider);
        System.out.println(userManagerWs.getUserInfo());
    }
}
