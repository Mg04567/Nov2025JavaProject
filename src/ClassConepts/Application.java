package ClassConepts;

public class Application {
	String name;
	int age;
	final static int wheels=4;  //common values, to make it a onstant value we can add final
	
	public void get() {
		System.out.println("get method");
	}

	public static void set() {
		System.out.println("set method");
	}
	
	
	
	public static void main(String[] args) { //Calling methods,buisness logic will not be here.
		Application a1=new Application();
		a1.get();
		Application.set();
		
	}

}
