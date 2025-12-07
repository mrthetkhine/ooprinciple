package com.turing.oop.inheritance;

public class Teacher extends Human{

	public Teacher(String name, int age) {
		super(name, age);
	}
	public void work()
	{
		System.out.println(this.name+ " teach");
	}
}
