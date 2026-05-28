package itc;

public class RestaurantSystem 
{
   public static void main(String [] args )
   {
	    
	 System.out.println("Welcome to KFC Restaurant!!!");

	 Restaurant restaurant = new Restaurant("KFC");
	 Waiter waiter = new Waiter(restaurant);
	 Chef chef = new Chef(restaurant);

	 waiter.acceptOrder("fried chicken");
	        
	 waiter.start();
	 chef.start();
	   
   }
}
