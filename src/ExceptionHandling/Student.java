package ExceptionHandling;

public class Student {
	
	public static void t1() {
		System.out.println("t1 method");
		t2();
	}

	public static void t2() {
		System.out.println("t2 method");
		try {
		t3();
		}
		catch(ArithmeticException e) {
			System.out.println("AE is coming...");
			e.printStackTrace();
		}
	}
	
	public static void t3() throws ArithmeticException{		//The exception occurs in this method, t3 doesn't want to handle the exception hence
		System.out.println("t3 method");					//it throws the exception to t2 method to handle it.
		int i=9 / 0;			//AE
	}
	
	public static void main(String[] args) {
		
		t1();
		System.out.println("Bye");
	}

}
