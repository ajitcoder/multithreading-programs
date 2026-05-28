package com.mt.july24;

public class OlaRidingApp {

	public static void main(String[] args) throws InterruptedException {
		
		RideRequest rr=new RideRequest();
		FareCalculation fc=new FareCalculation();
		DriverAssignment da=new DriverAssignment();
		LiveTracking lt=new LiveTracking();
		PaymentProcessing pp=new PaymentProcessing();
		RatingSystem rs=new RatingSystem();
		rr.start();
		fc.start();
		rr.join();
		fc.join();
		da.start();
		da.join();
		lt.start();
        lt.join();
        pp.start();
        pp.join();
        rs.start();
		
		

	}

}
