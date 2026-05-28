package com.mt.july24;

public class LiveTracking  extends Thread{

	@Override
	public void run()
	{
		for(int i=20;i<=100;i=i+20) {
		System.out.println("Updating ride location... "+i+ "% completed");
		
		try {
			Thread.sleep(1500);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
	}
		System.out.println("Ride completed!");
		}

}
