package ClassConepts;

public class UserInterview {

	String name;
	int age;
	String city;
	
	public static void main(String[] args) {
		UserInterview u1=new UserInterview();
		u1.name="Uma";
		u1.age=32;
		u1.city="Bangalore";
		
		UserInterview u2=new UserInterview();
		u2.name="Snehal";
		u2.age=30;
		u2.city="Pune";
		
		UserInterview u3=new UserInterview();
		u3.name="Vijay";
		u3.age=35;
		u3.city="LA";
		
		UserInterview u4=new UserInterview();
		u4.name="Naveen";
		u4.age=35;
		u4.city="LA";
		
		System.out.println(u1.name + " " +u1.age + " " + u1.city);
		System.out.println(u2.name + " " +u2.age + " " + u2.city);
		System.out.println(u3.name + " " +u3.age + " " + u3.city);
		System.out.println(u4.name + " " +u4.age + " " + u4.city);
		
		System.out.println("=====================");
		
		u1=u2;    //u1 will start pointing to u2, u1 values will not be used
		System.out.println(u1.name + " " +u1.age + " " + u1.city);  // Snehal
		System.out.println(u2.name + " " +u2.age + " " + u2.city);	// Snehal
		System.out.println(u3.name + " " +u3.age + " " + u3.city);	//	Vijay
		System.out.println(u4.name + " " +u4.age + " " + u4.city);	//	Naveen
		
		System.out.println("=====================");
	
		u2=u3;		//u2 will point to u3 , u1 will remain poiting to u2
	
		System.out.println(u1.name + " " +u1.age + " " + u1.city);  // Snehal
		System.out.println(u2.name + " " +u2.age + " " + u2.city);	// Vijay
		System.out.println(u3.name + " " +u3.age + " " + u3.city);	//	Vijay
		System.out.println(u4.name + " " +u4.age + " " + u4.city);	//	Naveen
		
		System.out.println("=====================");
		
		//u3=u1;  //u3 is pointing to u1 but u1 is already pointing to u2, so u1 and 
	
		u3=u4;  // u3 is pointing to u4, u1 is pointing to u2, u2 to u3
		System.out.println(u1.name + " " +u1.age + " " + u1.city);  // Snehal
		System.out.println(u2.name + " " +u2.age + " " + u2.city);	// Vijay
		System.out.println(u3.name + " " +u3.age + " " + u3.city);	//	Naveen
		System.out.println(u4.name + " " +u4.age + " " + u4.city);	//	Naveen
	

		System.out.println("=====================");
	
		u4=u1;	 //u1 to u2, u2 to u3, u3 to to u4, u4 to u1 ==>u2
		System.out.println(u1.name + " " +u1.age + " " + u1.city);  // Snehal
		System.out.println(u2.name + " " +u2.age + " " + u2.city);	// Vijay
		System.out.println(u3.name + " " +u3.age + " " + u3.city);	//	Naveen
		System.out.println(u4.name + " " +u4.age + " " + u4.city);	//	Snehal
	}

}
