package com.ritesh.lab4.ex1;

public class Account {
	public static long nextAccNum = 10001;
	
	protected long accNum;
	protected double balance;
	protected Person accountHolder;
	
	public Account(Person accountHolder,double balance) {
		this.accNum = nextAccNum++;
		this.accountHolder = accountHolder;
		this.balance = balance;
	}
	
	public void deposit(double amount) {
		balance += amount;
	}
	
	public boolean withdraw(double amount) {
		if(balance - amount >= 500) {
			balance -= amount;
			return true;
		}
		return false;
	}
	public double getBalance() {
        return balance;
    }

    public long getAccNum() {
        return accNum;
    }

    public Person getAccountHolder() {
        return accountHolder;
    }
	
}
