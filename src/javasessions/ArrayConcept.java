package javasessions;

import java.util.Arrays;

public class ArrayConcept {

	public static void main(String[] args) {
		
		int i[]=new int[5]; //range=0-4,li=0,hi=4,length=5
		i[0]=10;
		i[1]=20;
		i[3]=30;
		//i[5]=50; //Array IOB error as the array size is exceeding.
		System.out.println(i[4]); // ==> if no value is assigned the default value 0 is given forthe integers.
		
		
		byte b[]=new byte[2]; //range=0-1, li=0, hi=1, length=2.
		
		short s[]=new short[3]; //range=0-2 ,li=0 , hi=2 length=3.
		
		float marks[]=new float[5];  //range=0-4 , hi-4 , li=0 ,length=5
		marks[0]=12.33f;
		marks[1]=30.23f;
		marks[2]=20.33f;
		marks[4]=100;
		System.out.println(marks[0]); 
		System.out.println(marks[2]); 
		System.out.println(marks[3]); 
		System.out.println(marks[4]); 
		
		
		
		char ch[]=new char[4]; //range=0-2 , hi=2,li=0 length=3
		
		ch[0]='a';
		ch[1]='b';
		ch[2]='1';
		//ch[3]=' ';  //Gives ASCII value of space is 32.
		
		System.out.println(ch[0]);
		System.out.println((int)ch[3]);  //if no value is given in char it takes an empty value.
		System.out.println("===================");
		
		boolean flag[]=new boolean[2];
		flag[0]=true;
		//flag[1]=false;
		
		System.out.println(flag[1]);  //default value of boolean iis false.
		System.out.println(Arrays.toString(flag));
		System.out.println("===================");
		
		String browser[]=new String[4];
		browser[0]="Chrome";
		browser[1]="safari";
		browser[2]="edge";
		System.out.println(browser[0]);
		//System.out.println(browser[4]); //AIOB
		System.out.println(browser[3]);  //NULL
		System.out.println(Arrays.toString(browser));
		
		for (int d= 0; d <=browser.length-1; d++) {
		System.out.println(browser[d]);	
		}
		
		
		System.out.println("===================");
		
		int m[]=new int[4];
		m[0]=20;
		m[2]=30;
		m[3]=40;
		System.out.println(m);  //This will give the garbage value or memory value of m.
		
		System.out.println(Arrays.toString(m));
		System.out.println(m.length);
		
		for (int j = 0; j <=m.length-1; j++) {
			System.out.println(m[j]);
			
			System.out.println("===================");
			
//		int p[]=new int[-1];	 //this will give NegativeArraySizeException.
			
			int c[]=new int[0];
			System.out.println(Arrays.toString(c));
			System.out.println(c.length);
			
		
		

		}
	}

}
