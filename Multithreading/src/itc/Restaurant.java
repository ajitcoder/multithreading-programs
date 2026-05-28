package itc;

public class Restaurant 
{
	
	private String name;
	private String order;
	private  boolean isOrderReady = false;
	
	public Restaurant(String name)
	{
		
		this.name = name;
	}
	
	public synchronized void placeOrder(String order) 
	{
		
		this.order = order;
		System.out.println("Waiter: Placed order for "+order);
		
		while(!isOrderReady)
		{
			try
			{
				wait();
			}
			catch(InterruptedException e)
			{
				System.out.println(e);
			}
			isOrderReady=true;
			
		}
System.out.println("Waiter: Serving the "+this.order);
isOrderReady=false;
		
	}
	public synchronized void prepareOrder() 
	{
		if(!isOrderReady)
		{
	System.out.println("Chef: Preparing fried chicken");
	try
	{
		Thread.sleep(3000);
	}
	catch (InterruptedException e) 
	{
		
		e.printStackTrace();
	}
		}
	System.out.println("Chef:" +this.order+" is ready!");
		//isOrderReady=false;

	notify();
	
}
}
