package multithreadingMCQ;

class Test34 extends Thread
{
	public void run()
	{
		for(int i=0; i<=10; i++)
		{
			System.out.println("Hello Welcome here.."+i);
		}
	}
}
public class Test1
{
	public static void main(String[] args) 
	{
		Test34 t = new Test34();
		t.start();
		t.start();
	}
}

