package superKeyword;



public class Car extends Vehicle{

	public final int minspeed =200;
	
	public Car() {
		this(100);
		System.out.println("Car------Default Constructor");
	}
	
	public Car(int a) {
		super(10, 20);
		System.out.println("Car----One parameter Construtor" +a);
	}
	
	public Car(int a, int b) {
		super();
		System.out.println("Car---Two parameter Costructor" + a+b);	
	}
	
	public void start() {
		System.out.println("Car --- start");
	}
	
	
}
