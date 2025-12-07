package com.turing.oop.solid.di;

public class Car {
	Engine engine;
	
	public Car(Engine engine)//abstraction
	{
		this.engine = engine;
	}
	public void start()
	{
		System.out.println("Car start");
		this.engine.start();
	}
}
