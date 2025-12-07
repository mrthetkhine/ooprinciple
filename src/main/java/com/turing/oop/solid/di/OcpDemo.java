package com.turing.oop.solid.di;

public class OcpDemo {
	public static void main(String[]args)
	{
		Engine engine = new SolarEngine();
		//engine = new InvalidEngine();
		Car car = new Car(engine);
		car.start();
	}
}
