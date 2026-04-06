package StringConstantPool;

public class StringManipulationMethods {

	public static void main(String[] args) {
		String str="hi this is my java code and i am so happy";
		System.out.println(str.length());
		
		System.out.println(str.charAt(1));

		System.out.println(str.charAt(22));	
		
		//System.out.println(str.charAt(26));  //Gives AIOB error as the value is outside the string length
		
		System.out.println(str.indexOf('i'));  //This gives first occurrence of i at 1 position
		
		System.out.println(str.indexOf('i', str.indexOf('i')+1));  //This gives second occurrence of i at 5 position
		
		System.out.println(str.indexOf('i', str.indexOf('i', str.indexOf('i')+1)+1)); //this gives occurrence of i at 8 place
		
		System.out.println(str.indexOf('i',str.indexOf('i', str.indexOf('i', str.indexOf('i')+1)+1)+1));//4th occurrence
		
		System.out.println(str.indexOf("java"));
		
		System.out.println(str.indexOf("test")); //If the value is not there it'll return -1
		
		String msg="welcome admin";
		if (msg.indexOf("admin")==8) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		
			//TRIM
		String ex="     testing";
		System.out.println(ex.trim());
		
		//REPLACE
		
		String dob ="20/01/26";
		System.out.println(dob.replaceAll("20/01/26", "20-01-2026"));
		
		System.out.println("=========");
		String t1="       test   ing";
		System.out.println(t1.replaceAll(" ", ""));  //removes all spaces even in between the text values.
		
		System.out.println("============");
		
//		StringBuilder sb=new StringBuilder("   testing  ");
//		sb.replace(start, end, str)
//		System.out.println(sb);
//		
		
		String ab="pop";
		System.out.println(ab.toUpperCase());
		System.out.println(ab.toLowerCase());
		
		//Contains
		
		String test="product name is macbookpro";
		System.out.println(test.contains("macbookpro"));
		
		//Split
		
		String lang="java_python_rubyscript_ruby";
		
		String lg[]=lang.split("_"); //Here the entire string gets split based on _  Anything before that is 0 and after that is 1,2,3
		System.out.println(lg[0]);		//The split method takes an String array and hence we have to store the vlues in an array.
		
		String data="XxseleniumXxXTestingXXxXAutomationX";
		String dt[]=data.split("Xx");
		System.out.println(dt[0]);  //This will not return any value as there is non value before the starting Xx ===blank
		System.out.println(dt[1]);
		
		System.out.println(dt[2]);
		System.out.println(dt[3]);
		//System.out.println(dt[4]); 
		
		System.out.println("---------------");
		String TData= "Tom|SDET|IBM|Bangalore|24.55";
		String TD[]=TData.split("\\|");
		System.out.println(TD[1]);
		
		
		
		System.out.println("---------------");
		String myData= "Tom||SDET||IBM||Bangalore||24.55";
		String mD[]=myData.split("\\|\\|"); //this split doesn't work here as the | operator which is or operator,so we need to add
										//2backslashes before | operator , which is escaping the character
		System.out.println(mD[2]);
		
		
		System.out.println("---------------");
		String newData= "Tom.SDET.IBM.Bangalore.24.55";
		String nD[]=newData.split("\\.");
		System.out.println(nD[3]);
		
		System.out.println("---------------");
		
		String loop="I love java coding";//  Print in the form of I love "java" coding
		
		String loop1="I love \"java\" coding";
		System.out.println(loop1);
		
		String loop2 = "I love 'java' coding";
		System.out.println(loop2);
		
	}

}
