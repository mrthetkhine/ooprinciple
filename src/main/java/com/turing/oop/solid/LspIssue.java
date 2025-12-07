package com.turing.oop.solid;
class Bird { 
    public void fly() {
        System.out.println("Bird is flying...");
    }
}

class Penguin extends Bird { 
    public void fly() {
        throw new UnsupportedOperationException("Penguins can't fly!");
    }
}
public class LspIssue {
	public static void main(String[]args)
	{
		
	}
}
