package tuto;

class BankAccount {

    private String ownerName;
    private double balance;

    BankAccount(String name, double b){
        ownerName = name;
        balance = b;
    }

    void deposit(double a){
        balance = balance + a;
    }

    void withdraw(double a){
        if(balance >= a){
            balance = balance - a;
        }
    }

    double getBalance(){
        return balance;
    }

    String getOwnerName(){
        return ownerName;
    }

    void setOwnerName(String n){
        ownerName = n;
    }

    void setBalance(double b){
        balance = b;
    }

    public String toString(){
        return ownerName + " " + balance;
    }
}