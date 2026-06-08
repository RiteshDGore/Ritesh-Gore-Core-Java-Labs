package com.ritesh.lab4.ex1;

public class CurrentAccount extends Account{
	private double overDraftLimit;
	
	public CurrentAccount(Person accountHolder,double balance,double overDraftLimit) {
		super(accountHolder,balance);
		this.overDraftLimit = overDraftLimit;
	}
	
	@Override
	public boolean withdraw(double amount) {
		if(balance - amount >= -overDraftLimit) {
			balance -= amount;
			return true;
		}
		System.out.println("Overdraft limit exceeded!");
		return false;
	}
	
	
}
