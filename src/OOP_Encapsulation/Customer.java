package OOP_Encapsulation;

public class Customer {

	String name;
	int age;
	String city;
	char  gender;
	
	public Customer(String name,int age,String city,char gender) {
		this.name=name;
		this.age=age;
		this.gender=gender;
		this.city=city;
		
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	
}
