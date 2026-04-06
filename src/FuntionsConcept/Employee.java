package FuntionsConcept;

public class Employee {

	public void test() {     //No input parameter.
		System.out.println("test");
	}
	
	public void ClickButton(){
		System.out.println("Click on Login");
	}
	
public void add(int a, int b) {
		
		System.out.println("addition");
		int c=a+b;
		System.out.println(c);
	}
	
	public void login(String username,String password) {
		System.out.println("Username"  + username);
		System.out.println("Password"  + password);
		System.out.println(" Click on login");
	}
	
	public int sum(int d, int f) {  //return with input parameters
		int e=d+f;
		return e;  //return  keyword is used here
	}
	
	public String trainer() {    //return without any input parameters
		System.out.println("trainer name");
		return "Naveen";
		
		
	}
	
	
	
	public boolean isUserName(String username) {  //return with some parameters
		if(username.equals("naveen")) {
			return true;
		}else {
				return false;
			}
		
	}
	
	public static void main(String args[]) {
		Employee e1=new Employee();
		e1.test();  //calling the function.
	e1.ClickButton();  //here we can call the second funtion using the copy of the 
		            //object.
	
	e1.add(10, 20);
	e1.login("un","pwd");
	int s=e1.sum(50, 60);
	System.out.println(s);  //Here s can be used any nunmber of times, reusability
	System.out.println(s+30);
	String t=e1.trainer();
	System.out.println(t);
	
	Boolean flag=e1.isUserName("Harish");
	System.out.println(flag);
	if(flag) {
		System.out.println("increase the salary");
	}
	}
	
	
	
}
