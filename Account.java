import java.util.*;

class Account {
    String accNumber;
    double balance;

    Account(String accNumber, double balance) {
        this.accNumber = accNumber;
        this.balance = balance;
    }
}

class Bank {
    ArrayList<Account> accounts = new ArrayList<>();

    void addAccount(Account acc) {
        accounts.add(acc);
    }

    void removeAccount(Account acc) {
        accounts.remove(acc);
    }

    void deposit(Account acc, double amount) {
        acc.balance += amount;
    }

    void withdraw(Account acc, double amount) {
        if (acc.balance >= amount) {
            acc.balance -= amount;
        } else {
            System.out.println("Insufficient funds!");
        }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        Account a1 = new Account("101", 1000);
        bank.addAccount(a1);

        bank.deposit(a1, 500);
        System.out.println("Balance: " + a1.balance);

        bank.withdraw(a1, 200);
        System.out.println("Balance: " + a1.balance);
    }
}
