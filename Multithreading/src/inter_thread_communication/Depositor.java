package inter_thread_communication;

public class Depositor extends Thread 
{
	private Account account;
	
	public Depositor(Account account)
	{
		this.account=account;
	}
	
	@Override
	public void run()
	{
	int[]arr= {2000,3000,4000};
	for(int a:arr) 
	{
		account.deposit(a);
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
