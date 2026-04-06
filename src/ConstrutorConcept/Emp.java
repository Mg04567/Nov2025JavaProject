package ConstrutorConcept;

public class Emp {

	String name;
	int age;
	char gender;
	String city;
	boolean isActive;
	double salary;
	String dob;
	
	//AC: WAP to create an employee registration form:
	//1.Emp can be registered with name, age city.
	//2.Emp can be registered with name, age city,gender.
	//3.Emp can be registered with name, age dob city
	//4.Emp can be registered with all values.
	
	
	public Emp(String name,int age,String city) {
		//G=L;
		//this.G=L;
		this.name=name;
		this.age=age;
		this.city=city;
	}
	
	public Emp(String name,int age,String city,char gender) {
		
		this.name=name;
		this.age=age;
		this.city=city;
		this.gender=gender;
	}
	
	public Emp(String name,int age,String city,String dob) {
		this.name=name;
		this.age=age;
		this.city=city;
		this.dob=dob;
	}
	
	
	public Emp(String name, int age, char gender, String city, boolean isActive, double salary, String dob) {
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.city = city;
		this.isActive = isActive;
		this.salary = salary;
		this.dob = dob;
	}

	public static void main(String[] args) {
		Emp e1=new Emp("Radha"  , 25, "Bangalore");
System.out.println(e1.name + " "+ e1.age + " " + e1.city);   //Here if user has only name and other fields apart from the initialized
						//constructor the objects cannot be created.
	
	Emp e2=new Emp("Latha", 26, "Gujarat", 'F') ;
	System.out.println(e2.name + " "+ e2.age + " " + e2.city + " "+ e2.gender);
	
	}
	
	
	
}
