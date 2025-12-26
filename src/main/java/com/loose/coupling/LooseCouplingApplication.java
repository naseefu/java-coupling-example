package com.loose.coupling;


import com.loose.coupling.impl.WebServiceDatabase;

public class LooseCouplingApplication {

    // this class is managing all the object creation
    // if the management of object is managed by framework, it is called ioc
    public static void main(String[] args) {

        // with normal database
        //UserDataProvider userDataProvider = new UserDatabase();

        // with webservice
        UserDataProvider userDataProvider = new WebServiceDatabase();

        // here we added new provider, but we didn't do any updates inside other codes, that is why it is
        // loose coupling

        UserManager userManager = new UserManager(userDataProvider);
        System.out.println(userManager.getUserInfo());
    }

}
