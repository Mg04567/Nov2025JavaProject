package javasessions;

public class AssignmentFour {

	public static void main(String[] args) {
//1. WAP to print following output:
		
		for (int i = 0; i < 5; i++) {
			System.out.println("I am Batman ");
		}

		System.out.println("==============");
		
//2. WAP to print following output: I am Batman10
		
		
			for ( int j = 0; j <=10; j++) {
				System.out.println("I am Batman" + j);
				}
			
//3. WAP to print 10 to 1 using for, while and do-while loop			
		
	for (int i = 10; i>=1; i--) {
		System.out.println(i);
	}	
		
	System.out.println(" Using while loop ==============");
	
	int i=10;
	while (i>=1) {
		System.out.println(i);
		i--;
	}
	System.out.println(" Using Do while loop ==============");	
	int j=10;
	do {
		System.out.println(j);
		j--;
	} while (j>=1);
	

//4. Write a program in Java to print "Hello World" ten times using while loop
	
	int m=1;
	while(m<=10) {
		System.out.println("Hello World");
		m++;
	}

	System.out.println(" Using Do while loop ==============");
	
//5. Write a program in Java to print all the multiplication of 5 from 1 to 100 using while /for/do-while loop	
	
	
	for (int b = 1; b<=100; b++) {
		if(b%5==0)
		System.out.println(b);
		}
	System.out.println(" Using while loop ==============");
	
	int b=1;
	while(b<=100) {
		if (b%5==0)
		System.out.println(b);
		b++;
	}
	
	System.out.println(" Using do while loop ==============");
	
	int b1=1;
	do {
		
		if (b1%5==0)
		{
		System.out.println(b1);
		}
		b1++;
			}while(b1<=100);
	
	System.out.println(" Using do while loop ==============");
		
// 6.Print all odd and even numbers between 1 to 100

	int k=0;
	while(k<=100) {
		if(k%2==0) { 
			System.out.println(k +" Number is even");
			k++;
		}
			else {
				System.out.println(k +" Number is odd");
				k++;
			}
			}
		
	System.out.println(" Using for loop ==============");
	
	String evenNumberList="";
	String oddNumberList="";
	for (int c = 0; c <=100; c++) {
		if(c%2==0) { 
			evenNumberList = (evenNumberList + c +",");
			
		}
		else {
		oddNumberList=(oddNumberList +c + ",");
		}
	}
		System.out.println("evenNumberList :" + evenNumberList);
		System.out.println("oddNumberList : " + oddNumberList);
	
	 
	System.out.println(" Using do while loop ==============");

	int k3=0;
	do {
		if(k3%2==0) { 
			System.out.println(k3 +" Number is even");
		}
		else {
			System.out.println(k3 +" Number is odd");
		}k3++;
	
	}while(k3<=100);
	
	System.out.println("  ==============");
	
//7. Below program generates an infininte loop
	
	int i2 = 1;

	while(i2<=1){

	System.out.println("Hi Java");
break;
	}
	
//8. Print A-Z , a-z, 0-9 with  the respective ASCII numbers the console one using while and for loop.

	
	System.out.println("  ==============");
	

for (char  ch= 'a'; ch <= 'z'; ch++) {
	System.out.println(ch + "=" + (byte)ch);
}

System.out.println("  ==============");

for (char ch1 = 'A'; ch1 < 'Z'; ch1++) {
	System.out.println(ch1  + " = " +(byte)ch1);
}
	
for (char ch2 ='0'; ch2<='9'; ch2++) {
	System.out.println(ch2 + "=" + (byte)ch2);
}
	
System.out.println(" Using while loop ==============");

	char f='0';
	while (f<='9') {
		System.out.println(f +  "="  + (byte)f);
		f++;
	}
	System.out.println(" Using DO while loop ==============");	
	
	char f1='0';
	do {
		System.out.println(f1 +  "="  + (byte)f1);
		f1++;
	} while (f1<='9');

	System.out.println("  ==============");

//9. Print the following series:  1.0 2.0 3.0  ...... 10.0  , 0 9 18 27 36 …99	
	
	for (double l = 1.0; l <= 10.0; l++) {
		System.out.println(l);
	}
	
	System.out.println("  ==============");
	
	for (int n= 0; n <=100; n++) {
		if(n%9==0) {
			System.out.print(n + " , ");
	}
	}
	
	System.out.println("  ==============");
	
	
	System.out.println("  ==============");
	
	// Print only vowels (aeiou) using for and while loop. Start the loop from ‘a‘ to ‘z‘.
	
	for (char h = 'a'; h <= 'z'; h++) 
	{
		if(h=='a' || h=='e' || h=='i' || h=='o' || h=='u') {
			System.out.println(h + "is  vowel");
			
		}
			else {
				System.out.println(h + "is a  consonant");	
		}
		}	
	
	System.out.println("  ============== Using while loop");
	
	char h1='a';
	while(h1<='z') {
		if(h1=='a' || h1=='e' || h1=='i' || h1=='o' || h1=='u') {
			System.out.println(h1 + " is a vowel");
		}
//		else {
//			System.out.println(h1 + " is a  consonant");	
	//}
	h1++;
	}
	
	
	
	//Print 1 to 10 and break the loop once you find the multiplication of 7 with a message "bye, see you tomorrow".
	
	System.out.println("  ==============");
	for (int e= 1; e <=10; e++) {
			System.out.println(e);
	if(e%7==0) {
		System.out.println("bye, see you tomorrow");
		break;
	}
		
	}
	
	//Print only vowels (aeiou) using for and while loop. Start the loop from ‘a‘ to ‘z‘.
	
	
	
	
	}
	}


