package superKeyword;

public class Vehicle {
	
	public Vehicle() {
		this(100);
		System.out.println("Vehicle-----default Construtor");
		
	}
	
		public Vehicle(int a) {
			System.out.println("Vehicle one parameter"  +  a);
	}
	
	
	public Vehicle(int a , int b) {
		System.out.println("Vehicle two parameter"  +  a+b);
	}
	
	
	
}
