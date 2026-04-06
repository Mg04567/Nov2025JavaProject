package FuntionsConcept;

public class ArithmeticOperations {

	//Methods Assignments:
	//Program to print addition/subtraction/multiplication/division of two numbers:
	//Program to print product of two double numbers:
	
	public int sum(int a,int b) {
		int c=a+b;
		return c;
	}
	
	public double multiply(double a,double b) {
		double c=a*b;
		return c;
	}
	
	public int div(int a,int b) {
		int c=a%b;
		return c;
	}
	
	public int subtraction(int a,int b) {
		int c=a-b;
		return c;
	}
	
	public static void main(String[] args) {
		ArithmeticOperations a1=new ArithmeticOperations();
		int d=a1.sum(10, 20);
		System.out.println("Addition of 2 numbers is : " +d);
		double d1=a1.multiply(20.5, 30.8);
		System.out.println("Multiplication of 2 numbers is : " +d1);
		
		
	}
	
	

}
