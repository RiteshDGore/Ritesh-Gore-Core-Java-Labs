package com.ritesh.lab4.ex1;

public class SavingsAccount extends Account{
	private final double minimumBalance = 500;
	
	public SavingsAccount(Person accountHolder,double balance) {
		super(accountHolder,balance);
	}
	
	@Override
	public boolean withdraw(double amount) {
		if(balance - amount >= minimumBalance) {
			balance -= amount;
			return true;
		}
		System.out.println("Minimum balance violation!");
		return false;
	}
	
}
