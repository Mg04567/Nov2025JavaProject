package ExceptionHandling;

public class Employee {
String name;
	public void testing() {
		System.out.println("A");
		System.out.println("A");
		System.out.println("A");
		try {
		int i=9%3;
		System.out.println("Hello");
		Employee obj=new Employee();
		obj=null;
		System.out.println(obj.name);
		
		}
		
		catch(NullPointerException n) {
			System.out.println("NPE is coming...");
			n.printStackTrace();
		}
		
		catch(ArithmeticException e) {          //Always these exceptions should be in the first.
			System.out.println("AE is coming");
			e.printStackTrace();
		}
		
		catch(RuntimeException r) {
			System.out.println("Runtime Exception is coming");
		}
		
		catch(Exception e) {
			System.out.println("Some exception is coming");
			e.printStackTrace();
		}
		
		catch(Throwable t) {
			System.out.println("Throwable error is coming");
		}
//		 catch(Error e) {
//			 System.out.println("Error is coming");   //This will never handle exceptions and when exception ours the program will not
										//execute further it'll terminate
//		 }
		
		
		
		System.out.println("Bye");
		
	}
	public static void main(String[] args) {
		Employee t=new Employee();
		t.testing();
				

	}

}
