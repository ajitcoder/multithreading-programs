package inter_thread_communication;

public class Drawer extends Thread
{
	private Account account;
	
	public Drawer(Account account) 
	{
		this.account=account;
	}
	
	@Override
	public void run()
	{
	int[]arr= {3000,2000,3000};
	for(int a:arr) 
	{
		account.withdraw(a);
		try 
		{
			Thread.sleep(1000);
		} 
		catch (InterruptedException e) 
		{
			
			e.printStackTrace();
		}
	}
		
	}
}
