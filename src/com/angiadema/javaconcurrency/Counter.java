package com.angiadema.javaconcurrency;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {
	
	// Create a counter variable of type AtomicInteger
	private AtomicInteger counter = new AtomicInteger(0);
	
	// Create a method to increment the counter by 1
	public int incrementCounter() {
		return counter.incrementAndGet();
	}
	
	// Create a method to decrement the counter by 1
	public int decrementCounter() {
		return counter.decrementAndGet();
	}
	
	// Create method to obtain counter value
	public int getCounter() {
		return counter.get();
	}
}
