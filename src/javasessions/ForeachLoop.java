package javasessions;

import java.util.Arrays;

public class ForeachLoop {

	public static void main(String[] args) {
		int m[]=new int[4];
		m[0]=10;
		m[1]=20;
		m[2]=30;
		m[3]=40;
		
//		for (int a= 3; a>=0 ; a--) { //here m should not be used as it is the name of the array
//			System.out.println(m[a]);
			
		for(int e : m)
			System.out.println(e);
		
		System.out.println("--------------------");
		
		float marks[]=new float[4] ;
		marks[0]=12.33f;
		marks[1]=20.34f;
		marks[2]=35.44f;
		
		for(float t : marks)
			System.out.println(t);
		
		System.out.println("--------------------");
		
	char ch[]=new char[3];
	ch[0]='s';
	ch[1]='7';
	
	for(char c: ch)
		System.out.println((int)c);
	
		System.out.println("--------------------");
	
	String empdata[]=new String[4];
	empdata[0]="Vijay";
	empdata[1]="Arun";
	empdata[2]="Ajay";
	empdata[3]="Pooja";
	
	System.out.println(Arrays.toString(empdata));
	for (int i =0; i<=empdata.length-1; i++) {
		System.out.println(empdata[i]);
	}	
	
	char ch1[]=new char[4];
	ch1[0]='a';
	ch1[1]='d';
	ch1[2]='h';
	ch1[3]='$';

	for(char h : ch1) {
	System.out.println(h);
	}
	
System.out.println("--------------------");
	
	String Browser[]=new String[4];
	Browser[0]="IE";
	Browser[1]="Safari";
	Browser[2]="Edge";
	Browser[3]="Chrome";
	
	for(String s : Browser){
	    System.out.println(s);
	
	
		}	
		
System.out.println("Reverse order--------------------");

	int num[]=new int[4];
	num[0]=1;
	num[1]=5;
	num[2]=8;
	num[3]=9;
	
	for (int i = 3; i>=0; i--) {
		System.out.println(num[i]);
	}
		
System.out.println("--------------------");
	
String employee[]=new String[4];
employee[0]="Vijay";
employee[1]="Anand";
employee[2]="Raja";
employee[3]="Ravi";

System.out.println(Arrays.toString(employee));
for (int i = 0; i <=employee.length-1; i++) {
	System.out.println(employee[i]);
	if(employee[i].equals("Raja")) {
		System.out.println("Salry is increased by 10%");
	}
		else {
			System.out.println("Salary is increased by 5%");
	}
}

for(String emp : employee) {
	System.out.println(emp);
	if(employee.equals("Raja")) {
		System.out.println("Salry is increased by 10%");
	}
		else {
			System.out.println("Salary is increased by 5%");
	}
	
}
	
	
	}}


