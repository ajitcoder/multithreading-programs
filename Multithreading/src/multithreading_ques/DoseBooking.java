package multithreading_ques;

public class DoseBooking 
{
	
	private boolean booked;
	
	public boolean bookDose()
	{
	if(isDoseBooked()) 
	{
		throw new RuntimeException("Dose already booked.");
	}
	else booked=true;
	
	return isDoseBooked();
	}
	public boolean isDoseBooked() {
		return booked;
	}

}
