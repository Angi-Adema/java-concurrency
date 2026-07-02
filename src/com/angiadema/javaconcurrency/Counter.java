package com.angiadema.javaconcurrency;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {
	
	// Create a counter variable of type AtomicInteger
	AtomicInteger counter = new AtomicInteger();
	
	// Create a method to increment the counter by 1
	public void incrementCounter() {
		counter.incrementAndGet();
	}
	
	// Create a method to decrement the counter by 1
	public void decrementCounter() {
		counter.decrementAndGet();
	}
}
