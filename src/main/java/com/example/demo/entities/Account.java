package com.example.demo.entities;

import java.beans.ConstructorProperties;

public class Account {
    private int id;
    private String name;
    private double balance;

    @ConstructorProperties({"id", "name", "balance"})
    public Account(int id, String name, double balance){
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public Account(int id, String name){
        this(id, name, 0.0);
    }

    public double deposit(double amount){
        if (amount >= 0){
            this.balance += amount;
        }

        return getBalance();
    }

    public double withdraw(double amount){
        if (amount >= 0){
            this.balance -= amount;
        }

        return getBalance();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", balance=" + balance +
                '}';
    }
}
