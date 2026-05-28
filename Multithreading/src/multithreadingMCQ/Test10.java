package multithreadingMCQ;

public class Test10 {
	 public static void main(String args[])
		{
	    new Thread()
		{
	    public void run()
		{
	      System.out.println("task one");
	    }
	    }.start();

	  new Thread()
	  {
	    public void run()
		{
	      System.out.println("task two");
	    }
	  }.start();
	  
	 }
	}
