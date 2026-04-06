package ExceptionHandling;

public class getMarks {

	
	public int marks(String name) {
		System.out.println("The final marks is:");
		if (name.equals("tom")) {
			System.out.println("get the final marks for :" +name);
			try {
			int i=9 / 0;			//Exception will occur, so return 80 and then finally block, if finally has return statement
									//it'll override other return statement and finally return statement will be executed.
			//int i=9/3;					//Exception will not be thrown , return 100, and finally block O/p, Now if finally block
										//has return 70 then it'll return only 70 as 70 will override 100.
			return 100;
		}
			catch(ArithmeticException e) {
				System.out.println("AE is coming");
				return 80;
				}
			finally{
			System.out.println("finally block is coming");
			return 70;
		}
	}	else if(name.equals("peter")){                   //This will return only 60 and exit theblock as finally is only for i block
		return 60;
	}
	else
	{
		System.out.println("Invalid Student");
		return -1;
	}
		
	}
		
	public static void main(String[] args) {
		getMarks m=new getMarks();
		int m1=m.marks("peter");
		
System.out.println(m1);
	}

	
}