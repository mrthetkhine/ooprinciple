package com.turing.oop.inheritance;

public class InheritanceDemo {
	public static void main(String[]args)
	{
		Human h = new Teacher("U Hla",30);
		
		h.work();
		
		h = new Doctor("Soe Maung",40);
		h.work();
	}
}
