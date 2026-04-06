package StringConstantPool;

public class StringConcept {

	public static void main(String[] args) {
		String x="Selenium";
		String y=x+"Automation";
		
		System.out.println(x);
		System.out.println(y);
		
		String s1="java";
		String s2="java";  //This will create only one String in SCP as no duplicate values allowed in SCP.
		
		String s3=new String("java"); //This will create a new string object "java" in SCP and also in heap memory, since java is 
									// already existing in SCP, the object will only  be created in heap memory as duplicates are not 
									//allowed in SCP but in heap memory any number of duplicates can be created.
		
		String s4=new String("java");
		
		String s5="java";
		
		System.out.println(s1==s2);
		System.out.println(s1==s5);
		System.out.println(s2==s5);
		
System.out.println(s1.equals(s4));  //this compares the direct values nd hence gives the result as true.
System.out.println(s1==s4);   //this compares the memory references rather than the values hence it gives false 

		String t1=new String("Playwright");  //This will create an object in heap memory with t1 as reference and an object in SCP
											//with no references, so when GC comes the value will be removed from SCP.
									//So new keyword will create unnecessary objects in SCP.Hence literals 		 always be used.
		String t2="Playwright";	 //this will create an object in SCP with t2 reference
	}

}