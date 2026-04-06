package javasessions;

public class StringConcatenation {

	public static void main(String[] args) {
		int x=10;
		int y=20;
		
		String a="Hello";
		String b="Selenium";
		
		
//System.out.println(x+y);
System.out.println(a + b  + " t ");
//System.out.println(a+b+x+y);
//System.out.println(a+b+(x+y));

double d=12.33;
double d1=14.55;

System.out.println(d+d1);
System.out.println(a+b+x+y+d+d1);
System.out.println(a+b+x+y+(d+d1));

char ch='d';
String s ="Testing";
System.out.println(ch+s);

char ch1='a';
System.out.println(ch+ch1);

System.out.println((byte)ch1);

System.out.println((char)98675);  //This will give ASCII value of 98675

System.out.println('a'+"A");

System.out.println(9/2.0);  //=======> will give 4.5

System.out.println(9.0/.0);  	//Infinity
System.out.println(9/0.0);  	//Infinity
System.out.println(9.0/9.0); 	//Infinity

//System.out.println(9/0);     //Arithmetic Exception

System.out.println(0/0.0);   //NAN  - no a number

System.out.println(0.0/0);		//NAN
System.out.println(0.0/0.0);	//NAN

//System.out.println(100/0);		//Arithmetic Exception

//System.out.println(9.99/0); 	//Arithmetic Exception


System.out.println(5 % 2);    //Answer will be 1
System.out.println(100 % 7);  // 2

String t="100";
System.out.println(t); 


boolean flag=true;
String b1="kumar";

System.out.println(flag + b1);  //truekumar....we can concatenate string and boolean

//System.out.println(flag + 'a'); //error here in mathematical operations char cannot be added with boolean

System.out.println('a' % 2); //Here remainder is 1 as ASCII value of a is taken.







	}


}

