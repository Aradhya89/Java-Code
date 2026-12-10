//  Create a BankAccount class with deposit, withdraw, and checkBalance methods.

public class Main{
    public static void main(String[] args){
        BankAccount Account1 = new BankAccount();
        
        Account1.deposit(30000);
        Account1.checkBalance();
        Account1.withdraw(1000);
        Account1.checkBalance();
        Account1.withdraw(1099);
        Account1.checkBalance();



    }
}

class BankAccount{
    private int balance;

    BankAccount(){
        this.balance = 0;
    }

    void checkBalance(){
        System.out.println("Avilable Bank balance :" + this.balance);
    }

    void deposit(int x){
        this.balance += x;
        System.out.println("Money Credit : " +x);
    }

    void withdraw(int x){
        this.balance -= x;
        System.out.println("Money Debited : "+ x);
    }
}


