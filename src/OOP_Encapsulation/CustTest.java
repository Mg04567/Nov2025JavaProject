package OOP_Encapsulation;

public class CustTest {

	public static void main(String[] args) {

		Customer c1=new Customer("Anand",25, "Bangalore", 'f');
		//Here we cannot display the values without the getter in the caller class.
		//Hence we have to call the getter methods.
		
		System.out.println(c1.getAge());
		System.out.println(c1.getCity());

//Here we'll be getting one set of values , to update the Values we would need setters
		
		c1.setAge(35);
		c1.setCity("Chennai");
		
		System.out.println(c1.getAge());
		System.out.println(c1.getCity());
	}

}
