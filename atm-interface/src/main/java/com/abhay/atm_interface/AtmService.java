package com.abhay.atm_interface;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AtmService {

    // Demo accounts and their balances
    private Map<String, Double> accounts = new HashMap<>();

    // Store transaction history
    private List<String> transactions = new ArrayList<>();

    private boolean active = true;

    public AtmService() {
        accounts.put("1001", 10000.0);
        accounts.put("1002", 5000.0);
    }

    // Get transaction history
    public List<String> getHistory() {
        return new ArrayList<>(transactions);
    }

    // Withdraw money
    public String withdraw(double amount) {

        if (!active) return "ATM session is closed.";
        if (amount <= 0) return "Enter a valid amount.";

        double balance = accounts.get("1001");

        if (amount > balance) {
            return "Insufficient balance!";
        }

        accounts.put("1001", balance - amount);

        transactions.add("Withdraw: Rs. " + amount);

        return "Withdrawal successful! Remaining balance: Rs. "
                + accounts.get("1001");
    }

    // Deposit money
    public String deposit(double amount) {

        if (!active) return "ATM session is closed.";
        if (amount <= 0) return "Enter a valid amount.";

        double balance = accounts.get("1001");

        accounts.put("1001", balance + amount);

        transactions.add("Deposit: Rs. " + amount);

        return "Deposit successful! New balance: Rs. "
                + accounts.get("1001");
    }

    // Transfer money
    public String transfer(String targetAccount, double amount) {

        if (!active) return "ATM session is closed.";
        if (amount <= 0) return "Enter a valid amount.";

        if (!accounts.containsKey(targetAccount)) {
            return "Account not found!";
        }

        if (targetAccount.equals("1001")) {
            return "Cannot transfer to your own account!";
        }

        double balance = accounts.get("1001");

        if (amount > balance) {
            return "Insufficient balance!";
        }

        accounts.put("1001", balance - amount);

        double receiverBalance = accounts.get(targetAccount);
        accounts.put(targetAccount, receiverBalance + amount);

        transactions.add("Transfer: Rs. " + amount
                + " to Account " + targetAccount);

        return "Transfer successful! Remaining balance: Rs. "
                + accounts.get("1001");
    }

    // Check balance
    public double getBalance() {
        return accounts.get("1001");
    }

    // Quit ATM
    public String quit() {
        active = false;
        return "Thank you for using our ATM!";
    }
}
