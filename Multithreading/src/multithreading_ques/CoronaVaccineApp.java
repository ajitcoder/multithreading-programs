package multithreading_ques;

public class CoronaVaccineApp {

	public static void main(String[] args) throws InterruptedException {
		User u1=new User("Rajesh",19,true);
		User u2=new User("Ramesh",17,true);
		Thread t1=new Thread(new Runnable() {

			@Override
			public void run() {
				u1.bookDose();
				u1.bookDose();
				
			}
			
		});
		Thread t2=new Thread(new Runnable() {
			
			@Override
			public void run() {
				u2.bookDose();
				
			}
			
		});
		t1.start();
		t1.join();
		t2.start();

	}

}
