package tuto;

public class TestBankAccount {

    public static void main(String[] args) {

        BankAccount b = new BankAccount("Ali",1000);

        b.deposit(200);
        b.withdraw(100);

        System.out.println(b);
    }
}