package com.turing.oop.solid.di;

//violate LSP
public class InvalidEngine extends Engine{

	@Override
	public void start() {
		throw new RuntimeException("Problem with start");
	}

}
