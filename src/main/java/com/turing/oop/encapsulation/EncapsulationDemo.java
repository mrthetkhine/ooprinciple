package com.turing.oop.encapsulation;

public class EncapsulationDemo {
	public static void main(String[]args) {
		BankAccount acc = new BankAccount();//0
		try {
			acc.credit(200);
		} catch (InvalidCreditException e) {
			
			System.out.println("Invalid credit "+e.getMessage());
		}
		try {
			acc.debit(100);
		} catch (InvalidDebitException e) {
			
			System.out.println("Invalid debit "+e.getMessage());
		}
		
		System.out.println("Get balance "+acc.getBalance());
	}
}
