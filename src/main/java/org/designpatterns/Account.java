package org.designpatterns;

//It represents the bank account:
public class Account {
    // Fields
    private float balance;

    public void  deposit(float balance) {
        this.balance += balance;
    }

    public void  withdraw(float balance) {
        this.balance -= balance;
    }

    // setter()
//    public void setBalance(float balance) {
//        if  (balance < 0) {
//            this.balance = balance;
//        }
//    }
    // getter()
    public float getBalance() {
        return balance;
    }
}
