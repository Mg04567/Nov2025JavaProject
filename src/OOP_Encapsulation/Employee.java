package OOP_Encapsulation;

public class Employee {
	
	private String name;
	private int age;
	private char gender;
	private boolean isActive;
	private double salary;
	
	public void setName(String name) {
		if (name!=null) {
			this.name=name;			
		}
		else {
			System.out.println("name cannot be null");
		}
		}

	public String getName() {
	return name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age>20) {
			this.age = age;
		}
		else {
			System.out.println("age cannot be less than 20.");
		}
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	
}