package com.turing.oop.encapsulation;

public class BankAccount {
	private double balance;

	public double getBalance() {
		return balance;
	}
	public void debit(double amount)throws InvalidDebitException
	{
		if(this.balance>= amount && amount >0)
		{
			this.balance -= amount;
		}
		else
		{
			throw new InvalidDebitException("Invalid debit with amount"+amount);
		}
		
	}
	public void credit(double amount)throws InvalidCreditException
	{
		if(amount >= 0)
		{
			this.balance += amount;
		}
		else
		{
			throw new InvalidCreditException("Invalid credit with amount "+amount);
		}
	}
}
