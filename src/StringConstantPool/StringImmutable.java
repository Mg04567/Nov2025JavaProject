package StringConstantPool;

public class StringImmutable {

	public static void main(String[] args) {
		String s="java";
		s=s+"testing";
		
		System.out.println(s);

		System.out.println("hello" +"java" +100 +12.33);
		
		int i=10;
		i=i+10;
		System.out.println(i);
		
		String str="Automation";
		str.concat("testing");
		System.out.println(str);  //str is still pointing to Automation , as we are just concatenating  str to testing but not assigning 
									//it to any values.
		
		
		String str1="Automation";
		str1=str1.concat("Testing");
		System.out.println(str1);  //Here str1 will be assigned new value and Automation will not be assigned to any reference and
									//will be removed by Garbage collector.
		
		
		StringBuilder sb=new StringBuilder("Java");
		sb.append("testing");
		System.out.println(sb);  //Here this gives the vlue as JavaTesting, the vaalue of sb gets changed here,hence this shows that
					//String buffers and builders are mutable.
	
		StringBuffer sbf=new StringBuffer("cypress");
		sbf.append("testing");
		System.out.println(sbf); 
	
	
	}

}
