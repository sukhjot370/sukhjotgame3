// WalletManager.java (basic backend logic placeholder)

public class WalletManager {
    private int balance;

    public WalletManager(int startingBalance) {
        this.balance = startingBalance;
    }

    public int getBalance() {
        return balance;
    }

    public boolean addMoney(int amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    public boolean withdrawMoney(int amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public boolean canPlay(int bet) {
        return balance >= bet;
    }

    public void playGame(int bet) {
        if (canPlay(bet)) {
            balance -= bet;
            // Game logic & matchmaking will be added later
        }
    }
}