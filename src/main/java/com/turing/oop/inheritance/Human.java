package com.turing.oop.inheritance;

public abstract class Human {
	String name;
	int age;
	
	public Human(String name,int age)
	{
		this.name = name;
		this.age = age;
	}
	abstract public void work();
	
	public void walk()
	{
		System.out.println(this.name + " walks ");
	}
	public void eat()
	{
		System.out.println(this.name + " eat ");
	}
}
