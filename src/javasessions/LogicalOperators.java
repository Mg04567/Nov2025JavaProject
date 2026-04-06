package javasessions;

public class LogicalOperators {

	public static void main(String[] args) {
		int i=10;
		int j=20;
		if (i>=10 & j>=20 & i>=30 & i<=0) {  //f & t & f & f====> f Hence it fails as false has been 
									//enountered but cheks all conditions.
			
			System.out.println("hi");
		}
		else {
			System.out.println("bye");  
		}
		
		System.out.println("And Operator ===================");
		
		if (i>=1 && j>=20 && i>=30 && i<=0) { //t && t && f ====short ciruit as false is enountered and 
												//hence stops.All conditions are not cheked.
			
			System.out.println("hi");
		}
		else {
			System.out.println("bye");
		}
		
		if (false & true & true & true & false & false) {  //f & t & t & t & f & f===> f
			System.out.println("hi");
		} else {
			System.out.println("Bye");
		}
		
		System.out.println("Or Operator ===================");
		
		if (i>=10 | j<=5|j<=2|j<1) {  //t |f|f|f  ====>true
			System.out.println("hi");
		}
		else {
			System.out.println("bye");
		
		}
		
		System.out.println("Or Operator ===================");
		
		
		if (i<=5 || j<=20||j<=2||j<1) {  //t||t||f||f  ====>true
			System.out.println("hi");
		}
		else {
			System.out.println("bye");
		
		}
		
		
		int a=100;
		int b =200;
		int c=50;
		int d=-400;
		
		if (a>b && a>c && a>d) { //f 
			System.out.println("a is the greatest number"  + a);
		} else if(b>c && b>d) { // t && t
			System.out.println("b is the greatest number: "  + b);
		}
		else if(c>d) // f
		{
			System.out.println("c is the greatest number :"  + c);
					}
		else {
			System.out.println("d is the greatest number :"  + d);
		}
		
		
		//Find the second largest number:
		
		int arr[]= {10,40,25,89,99};
		int high = 0;
		int sec = 0;
		for (int k = 0; k < arr.length; k++) {
			if (high <arr[k]) {
				sec=high;
				high=arr[k];
				
			} else if (sec < arr[k]){
				sec=arr[k];
				
			}
		}
		
		System.out.println("First highest number is " +high);	
		
		System.out.println("second highest number is " + sec);
		
		
		
	}
	
	
	
	
	
}
