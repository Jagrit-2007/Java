package CC2.threads;

class BankAccount {
    private int balance = 1000;

    // Non-synchronized withdraw method
    public void withdraw(String threadName, int amount) {
        System.out.println("[" + threadName + "] Checking balance... Current balance: " + balance);

        if (balance >= amount) {
            System.out.println("[" + threadName + "] Sufficient balance. Proceeding to withdraw " + amount);
            
            try {
                // 100ms delay simulating processing time
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            balance -= amount;
            System.out.println("[" + threadName + "] Withdrawal complete! Remaining balance: " + balance);
        } else {
            System.out.println("[" + threadName + "] Insufficient funds! Current balance: " + balance);
        }
    }

    public int getBalance() {
        return balance;
    }
}

public class NonSyncDemo {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> account.withdraw("Thread-1", 700));
        Thread t2 = new Thread(() -> account.withdraw("Thread-2", 700));

        System.out.println("--- Starting Non-Synchronized Test ---");
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance: " + account.getBalance());
    }
}