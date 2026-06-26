package bank;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

public class BankAccount {
    private String name;
    private int balance;
    private LocalDateTime dateOpen;
    private boolean isBlocked;
    private String number;
    public BankAccount(String name) {
        this.name = name;
        balance = 0;
        dateOpen = LocalDateTime.now();
        isBlocked = false;
        number = generateNumber();
    }
    private static final Random random = new Random();

    private String generateNumber() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public LocalDateTime getDateOpen() {
        return dateOpen;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDateOpen(LocalDateTime dateOpen) {
        this.dateOpen = dateOpen;
    }

    public void setIsBlocked(boolean isBlocked) {
        this.isBlocked = isBlocked;
    }

    public boolean deposit(int amount) {
        if (amount <= 0 || isBlocked) {
            return false;
        }
        balance += amount;
        return true;
    }
    public boolean withdraw(int amount) {
        if (amount <= 0 || isBlocked || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }
    public boolean transfer(BankAccount otherAccount, int amount) {
        if (otherAccount == null || otherAccount == this || amount <= 0 ||
                otherAccount.isBlocked || isBlocked || balance < amount) {
            return false;
        }
        balance -= amount;
        otherAccount.balance += amount;
        return true;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "name='" + name + '\'' +
                ", balance=" + balance +
                ", dateOpen=" + dateOpen +
                ", isBlocked=" + isBlocked +
                ", number='" + number + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return balance == that.balance && isBlocked == that.isBlocked &&
                Objects.equals(name, that.name) &&
                Objects.equals(dateOpen, that.dateOpen) &&
                Objects.equals(number, that.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, balance, dateOpen, isBlocked, number);
    }
}
