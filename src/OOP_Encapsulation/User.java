package OOP_Encapsulation;

public class User {
 private String name;
 private int age;
private String city;
 
public User(String name,int age,String city) {
	this.name=name;
	this.age=age;
	this.city=city;
	
}

	public void printuserInfo(){
		System.out.println(name);
		System.out.println(age);
		System.out.println(city);
	}

}
