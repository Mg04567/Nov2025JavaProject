package OOP_Inheritance;

public class Car extends Vehicle{

	public  int minspeed=100;
	
	public void start() {
		System.out.println("Car ---start");
	}

	
	public void stop() {
		System.out.println("Car ---stop");
	}
	
	public void refuel() {
		System.out.println("Car ----refuel");
	}
	
	@Override
	public void engine() {
		
		System.out.println("Car----engine");
		
		}
	
	public final void parts() {   //final methods cannot be overidden
		System.out.println("Car----parts");
	}
	
	public static void billing() {
		System.out.println("Car----billing"); //Once 
	}
	
	private void payment() {
		System.out.println("Car----payment");	
	}
	
	
	public int test(int a) {
		System.out.println("Car test" + a);
		return a;
	}
}
