package lab14;

class BankAccount {
    private int balance = 1000;

    synchronized void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " | Balance: " + balance);
    }

    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | Balance: " + balance);
        } else {
            System.out.println("Insufficient balance for withdrawal: " + amount);
        }
    }

    int getBalance() {
        return balance;
    }
}

class Client extends Thread {
    BankAccount account;

    Client(BankAccount account) {
        this.account = account;
    }

    public void run() {
        account.deposit(200);
        account.withdraw(150);
    }
}

public class Task4_BankSimulation {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Client c1 = new Client(account);
        Client c2 = new Client(account);
        Client c3 = new Client(account);

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("Final Balance: " + account.getBalance());
    }
}
