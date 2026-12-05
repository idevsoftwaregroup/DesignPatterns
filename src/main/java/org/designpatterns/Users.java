package org.designpatterns;

public class Users {
//    Fields
    public String userName;
    public String eMail;

    public Users(String userName, String eMail) {
        this.userName = userName;
        this.eMail = eMail;
    }


//    Methods
    public void sayHello() {
            System.out.println("Username is : " + userName);
            System.out.println("Email : " + eMail);
    }
}
