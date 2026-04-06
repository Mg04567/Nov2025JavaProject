package ConstrutorConcept;

public class Employee {
String name;
int age;
double salary;
boolean isActive;

public Employee() {    //Employee Class Constructor
 System.out.println("default construtor");	  //Constructor will be called directly when object is created
}


public Employee(int a) {
	System.out.println("1 parameter Constructor...." + a);
}

public Employee(int a, String b) {
	System.out.println("1 parameter Constructor...." +a+b);
}


	public static void main(String[] args) {
		Employee e1=new Employee(10, "Selenium");
		
//		e1.name="Tom";
//		e1.age=20;
//		e1.salary=25000;
//		e1.isActive=true;
//
//		
//		Employee e2=new Employee();
//		e2.name="Rajesh";
//		e1.age=25;
//		e1.salary=35000;
//		e1.isActive=true;
//		
//		Employee e3=new Employee();
//		e3.name="Lisa";
//		e3.age=20;
//		e3.salary=30000;
//		e3.isActive=true;
		
		
	}

}
