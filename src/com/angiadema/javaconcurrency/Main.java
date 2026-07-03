package com.angiadema.javaconcurrency;

public class Main {
	
	public static void main(String[] args) {
		
		// Create an instance of the Counter class to increment and 
		// decrement the counter
		Counter counter = new Counter();
		
		// Create an instance of thread 1 using Runnable interface
		// Override the run() method of Runnable to increment the counter
		Thread t1 = new Thread(new Runnable()
			{
				public void run() {
					
					// Print the incremented counter result each iteration
					System.out.println("Counter Increment:");
					
					// Print the starting value of 0
					System.out.print(counter.getCounter());
				
					// Implement a for loop to loop through and increment counter
					for (int i = 1; i <= 20; i++) {
						
						// Print counter result each iteration with a comma
						System.out.print(", ");
						System.out.print(counter.incrementCounter());
					}
				}
			});
		
		// Create an instance of thread 2 also using Runnable
		// Override the run() method of Runnable to decrement the counter
		Thread t2 = new Thread(new Runnable()
			{
				public void run() {
					
					// Print the decremented counter result each iteration
					System.out.println("\n\nCounter Decrement:");
					
					// Print the starting value of 20
					System.out.print(counter.getCounter());
					
					// Implement a for loop to decrement the counter
					for (int i = 20; i > 0; i--) {
						
						// Print counter result each iteration with a comma
						System.out.print(", ");
						System.out.print(counter.decrementCounter());
					}
				}
			});
	
		// Using a try/catch for thread error handling
		try {
			// Call the start() method from the Thread class to start the thread
			t1.start();
			
			// Call the join() method of the Thread class so the thread will wait for current
			// thread to conclude its process
			t1.join();
			
			t2.start();
			t2.join();
		
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.out.println("Thread was interrupted.");
		}
		
		// Print message notifying the program has completed.
		System.out.println("\n\nProgram is complete!");
	}
}
