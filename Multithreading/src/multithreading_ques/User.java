package multithreading_ques;

public class User 
{
	private String name;
	private VaccineEligibility eligibility;
	private DoseBooking doseBooking;
	
	public  User (String name, int age, boolean hasHealthCondition)
	{
		this.name = name;
		this.eligibility = new VaccineEligibility(age, hasHealthCondition);
		doseBooking=new DoseBooking();
	}
public boolean isEligible() {
	return eligibility.isEligible();
}
public void bookDose() {
	if(eligibility.isEligible()) {
		try {
			doseBooking.bookDose();
			System.out.println("Dose booked successfully for "+name);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	else {
		System.out.println(name+" is not eligible for the vaccine.");
	}
}
public boolean isDoseBooked() {
	return doseBooking.isDoseBooked();
}
}
