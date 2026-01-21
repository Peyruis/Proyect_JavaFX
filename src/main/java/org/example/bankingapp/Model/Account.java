package org.example.bankingapp.Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Account implements Serializable {
    private String username;
    private String password;
    private double balance;
    private List<Transaction> history;


    public Account(String usuario, String password, double saldoInicial) {
        this.username = usuario;
        this.password = password;
        this.balance = saldoInicial;
        this.history = new ArrayList<>();
        this.history.add(new Transaction("Apertura de cuenta", saldoInicial));
    }

    // Depositar
    public void deposit(double amount) {
        balance += amount;
        history.add(new Transaction("Depósito", amount));
    }

    // Retirar
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            history.add(new Transaction("Retiro", amount));
            return true;
        }
        return false; // Saldo insuficiente }
    }


    // Getters and Setters


    public String getUsername() {
        return  this.username;
    }



    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Transaction> getHistory() {
        return history;
    }

    public void setHistory(List<Transaction> history) {
        this.history = history;
    }
}
