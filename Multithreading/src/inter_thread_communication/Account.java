package inter_thread_communication;

public class Account
{
	private int balance = 0;
	
	public synchronized void withdraw(int amount)
	{
        while (balance < amount) 
        {
            System.out.println("Insufficient balance for withdrawal of " + amount + ". Waiting...");
            try
            {
                wait();
            } 
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }

        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | Remaining balance: " + balance);
        notifyAll();
    }

    public synchronized void deposit(int amount) 
    {
        balance += amount;
        System.out.println("Deposited: " + amount + " | Updated balance: " + balance);
        notifyAll();
    }
}
