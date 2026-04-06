package javasessions;

public class IfClassConcept {

	public static void main(String[] args) {
	
		if (true) {
			System.out.println("true");
		} else {
System.out.println("False");   //Dead code as the condition is only true and only if
								//will be executed, else is dead condtion.
		}

		boolean flag=false;
		if (flag) {
			System.out.println("Java");
		} else {
			System.out.println("Python");
		}
		
		if (false) {
			System.out.println("I love Java");   //Dead Code
		} else {
			System.out.println("Bye");
		}
		
	// Nested if statements	
	//	====================
		
		int marks=100;

		if(marks>=90){
			if (marks>=95){
		System.out.println("A");
			if (marks==100){
		System.out.println("A++");
			}
		}}
		else
		if(marks<=80){
		System.out.println("B");
		}
		else {
		System.out.println("no gradea");
		}	

		//===============================
		//Parallel if conditions
		String browser="opera";     //Here  all the if conditions will be checked which
		if(browser.equals("chrome")) {			//will consume performance of the code
			System.out.println("chrome");		//If first condition is satisfied remaining conditions should not be checked.
		}
		if(browser.equals("IE")) {
			System.out.println("IE");	
		} 
		if(browser.equals("opera")) {
			System.out.println("opera");	
		}
		if(browser.equals("firefox")) {
			System.out.println("firefox");	
		}
		else {
			System.out.println("Please pass the right Browser");
		}
	
		
		//=================================
		//if-elseif-elseif.....elseif
		
		String browser1="opera";     //Here  all the if conditions will be checked which
		if(browser1.equals("chrome")) {			//will consume performance of the code
			System.out.println("chrome");		//If first condition is satisfied remaining conditions should not be checked.
		}
		else if(browser1.equals("IE")) {
			System.out.println("IE");	
		} 
		else if(browser1.equals("opera")) {
			System.out.println("opera");	
		}
		else if(browser1.equals("firefox")) {
			System.out.println("firefox");	
		}
		else {
			System.out.println("Please pass the right Browser");
		}
		
		//=================================
		
		int age=20;
		if(age>=18) {
			System.out.println("Please continune to vote");
		}
		else {
			System.out.println("Not eligible to vote");
		}
		
	}

}
