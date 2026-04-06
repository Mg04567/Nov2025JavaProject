package superKeyword;

public class BMW extends Car{

	
	public int minspeed=300;
	// If we don't declare any Constructor Java will add a default constructor.
	//Before that Java will check in the parent class and the parent class constructor will be called.
	//If both Child and Parent have a Constructor then both the constructors will be called,First 
	//Parent Constructor will be called.
	
	
	public BMW() {
		this(20);
		System.out.println("BMW Defualt Constructor");
		
	}
	
	public BMW(int a) {
		super(100);
		System.out.println("BMW ----One Parameter Constructor"  + 	a);
		
	}
	
	public BMW(int a, int b) {
		super(a, b);
		System.out.println("BMW ---Two parameter Costructor" + " " + a+b);	
	}
	
	@Override
	public void start() {
		System.out.println("BMW-----start");
	}
}
