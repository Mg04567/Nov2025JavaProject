package javasessions;

public class AssignmentThree {

	public static void main(String[] args) {
		//Check the given char is vowel or consonant.

		char c = 'h';
		if
		(c=='a' || c=='e' || c=='i' || c=='o' || c=='u') {
		System.out.println("Vowel");
		}
		else
		{
		System.out.println(c + " is a consonant");
		}
System.out.println("==================Switch case");		
		
char ch='h';
switch (ch) {
case 'a':System.out.println("Vowel");
	break;
case 'e':System.out.println("Vowel");
break;
case 'i':System.out.println("Vowel");
break;
case 'o':System.out.println("Vowel");
break;
case 'u':System.out.println("Vowel");
break;
default:System.out.println("Consonant");
	break;
}
System.out.println("==================Switch case");

//Find out the greatest number out of four different given numbers:

int p1=67;
int p2=86;
int p3=98;
int p4=59;

if (p1>p2 && p1>p3 && p1>p4) {
	
	System.out.println( p1  + " is bigger number");
}
	else if (p2>=p1 && p2>=p3 && p2>=p4) {
		System.out.println(p2  + " is bigger number");
	}
	else if (p3>=p1 && p3>=p2 && p3>=p4) {
			System.out.println(p3  + "is bigger number");
	}
	else if (p4>=p1 && p4>=p2 && p4>=p3) {
		System.out.println(p4   + " is bigger number");
	}
	
System.out.println("==================");

//Write a Java program to test a number is positive or negative.

int a=89;
if (a%2==0) {
	System.out.println(a  + " is even number");
} else {
	System.out.println(a  + " is odd number");
}

//WAP to run your test cases in a specific environment like: QA, Stage, Dev, UAT, Prod using using Switch - Case

String env="QA";
switch (env) {
case "QA":
	System.out.println("QA environment");
	break;
case "Stage":
	System.out.println("Stage environment");
	break;
case "Prod":
	System.out.println("Prod environment");
	break;
case "UAT":
	System.out.println("UAT environment");
	break;
default:
	System.out.println("Enter the right environment");
	break;
}
	
	
System.out.println("==================================");	
	
	
//WAP to launch browsers using If-ElseIf and Switch Case.	
	
String browser="Chrome"	;

if (browser.equals("Chrome")) {
	System.out.println("Chrome Browser");
} else if(browser.equals("Firefox")){
	System.out.println("Firefox Browser");
}
else if(browser.equals("Safari")){
	System.out.println("Safari Browser");
}	
else if(browser.equals("IE")){
	System.out.println("IE Browser");
}
else {
	System.out.println("Enter correct Browser");
}

System.out.println("==================================");	

//Write a Java program to test a number is positive or negative

int l=-25;
if (l>0) {
	System.out.println("Number is positive");
	
} else if (l<0)
{
	System.out.println("Number is negative");
}


System.out.println("==================================");	

//WAP to define the interest rate on the basis of Loan type using Switch Case
	
String Loan="Education Loan";
double salary=30000;
double interestRate;
switch(Loan) {
case "Car Loan":
	interestRate=5.33;
	break;
case "Personal Loan":
	interestRate=4.33;
	break;
case "Housing Loan":
	if(salary<35000) {
		System.out.println("NOT APPLICABLE FOR Housing Loan");
		return;
	}
	interestRate=10.33;
	break;
case "Education Loan":
	interestRate=8.33;
	break;
default:
	System.out.println("Invalid loan type");
		return;
		
}

System.out.println("Interest rate for " + Loan + " is " + interestRate + "%");
















	}
}



