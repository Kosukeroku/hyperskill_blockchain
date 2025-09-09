import java.util.concurrent.atomic.AtomicLong;

class BankAccount {
    private AtomicLong balance;

    public BankAccount(long initialBalance) {
        balance = new AtomicLong(initialBalance);
    }

    public void deposit(long amount) {
        balance.addAndGet(amount);
    }

    public boolean withdraw(long amount) {
        if (balance.get() < amount) {
            return false;
        }
        balance.addAndGet(-amount);
        return true;
    }

    public long getBalance() {
        return balance.get();
    }
}