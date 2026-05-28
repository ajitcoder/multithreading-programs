package inter_thread_communication;

public class ATMMachine 
{

	public static void main(String[] args) 
	{
		
   Account a=new Account();
   Depositor dp=new Depositor(a);
   Drawer dr=new Drawer(a);
   dp.start();
   dr.start();
	}

}
