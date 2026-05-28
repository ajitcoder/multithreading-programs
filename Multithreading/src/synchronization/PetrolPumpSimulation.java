package synchronization;

public class PetrolPumpSimulation {

	public static void main(String[] args) {
		PetrolPump p=new PetrolPump();
		Car[]cars= {new Car("Nano",p),new Car("Hundai",p),new Car("BMW",p)};
		Thread[]t=new Thread[cars.length];
		for(int i=0;i<t.length;i++) {
			t[i]=new Thread(cars[i]);
		}
		for(int i=0;i<t.length;i++) {
			t[i].start();
			try {
				t[i].join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}

}
