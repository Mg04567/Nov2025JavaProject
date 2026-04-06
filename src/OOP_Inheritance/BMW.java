package OOP_Inheritance;

public class BMW extends Car{   //Car is parent class and BMW is child class

	public int minspeed=200;
	
	
	public void dashboard() {
		System.out.println("Dashboard details");
		System.out.println(super.minspeed);   //parent lass speed
		System.out.println(minspeed);//BMW class speed
	super.start();
	start();
	
	}
		
	
	@Override
	public void start() {
		System.out.println("Start method");
		System.out.println("BMW---start");
		super.start();
		System.out.println("BMW ====startnow");
		System.out.println(minspeed);			// This will all BMW speed
		System.out.println(super.minspeed);		//This will call Car speed.
		//super.minspeed=300;  Value can be reassigned if the variable is not set as final.
		
	}
	
	public void autoparking() {
		System.out.println("BMW---autoparking");
	}
	
	@Override   //Overrides the grandparent method
	public void engine() {
		System.out.println("BMW---engine");
	}
	
	//public final void parts() {   Final methods cannot be overridden.
		
	//}

	//@Override
public static void billing() {  //Static methods also cannot be overridden it just becomes an individual
								//method of BMW class.
								//This concept is called Method Hiding
	System.out.println("BMW----billing");	
	}

private void payment() { // Private methods cannot be overridden but the exact same method can be delared 
						//in parent and child classes.
	
}

@Override
public int test(int b) {
System.out.println("BMW test"  + " " + b);
return b;
}
}
