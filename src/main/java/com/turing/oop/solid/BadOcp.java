package com.turing.oop.solid;

class Engine
{
	void start()
	{
		System.out.println("Engine start");
	}
}
class Car 
{
	Engine engine = new Engine();
	void start()
	{
		System.out.println("Car start");
		this.engine.start();
	}
}
public class BadOcp {
	public static void main(String[]args)
	{
		Car car = new Car();
		car.start();
	}
}
