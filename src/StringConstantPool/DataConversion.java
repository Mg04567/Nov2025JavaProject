package StringConstantPool;

public class DataConversion {

	public static void main(String[] args) {
		String x="100";
		System.out.println(x+20); //This will give value of 10020, hence we have to convert String to int

	int i=Integer.parseInt(x);
	System.out.println(i+20);  //Here the value of x is converted to Integer.
	
//	String y="100A";
//	int j=Integer.parseInt(y);
//	System.out.println(j+20);  //This will give NumberFormatException as ParseInt can convert only pure Strings to Integer , it cannot
//								//convert AlphaNumeri values to Integer .


	//Double To String:
	String s="100.12";
	System.out.println(s+20);  //This gives concatenated value
		
double d=Double.parseDouble(s);
System.out.println(d+20);  //This converts String to Double


System.out.println("===========");
//Boolean to String
String isActive="true";
boolean isAct=Boolean.parseBoolean(isActive);
//System.out.println(isAct);   
if (isAct) {                     //if condition accepts only the boolean value ,A string value will give error.
	System.out.println("Login to App");
}


//Integer to String:

int j=100;
String j1=j+"";
System.out.println(j1);  //This converts Integer to String

String j2=String.valueOf(j);
System.out.println(j2.length());  //j2 is a  String value now

//Double to String:
String  d1=String.valueOf(12.33);
System.out.println(10+d1);  //Here double value is converted into String Hnce concatenation happens

//Boolean to String:

boolean flag=true;
String fg=String.valueOf(flag);
System.out.println(fg+20);

System.out.println(Integer.MAX_VALUE);
System.out.println(Byte.MIN_VALUE);
	}

}
