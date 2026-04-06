package javasessions;

public class SwitchCase {

	public static void main(String[] args) {
		String browser=" chrome ";
		int version=10;
		switch (browser.toLowerCase().trim()) {
		case "chrome":
			
				
				switch (version) {						//NESTED SWITCH
				case 10:
					System.out.println("chrome 10.0");
					break;

				default:
					break;
				}
			System.out.println("chrome");	
			break;
		case "firefox":
			System.out.println("firefox");
			break;
		case "opera":
			System.out.println("opera");
			break;
		case "safari":
			System.out.println("safari");
		break;

		default:
			System.out.println("not valid browser");
			break;
				
		}
		System.out.println("bye");

		
	int marks=91;			//Such kind of nunmber problems switch case should  
	switch (marks) {		//not be used as we cannot define a range like >=,<= ,between
	case 90:				//we have  to use if else, if-elseif...
		System.out.println("A++");
		break;
	case 80:
		System.out.println("A");
		break;
	case 50:
		System.out.println("B");
		break;	
	case 0:
		System.out.println("Failed");
		break;	
	default:
		System.out.println("Invalid");
		break;
	}
		
	
	char ch='t';
	switch (ch) {
	case 'a':
		System.out.println("a is a vowel");
		break;
	case 'e':
		System.out.println("e is a vowel");
		break;
	case 'i':
		System.out.println("i is a vowel");
		break;
	case 'o':
		System.out.println("o is a vowel");
		break;
	case 'u':
		System.out.println("u is a vowel");
		break;
	default:
		System.out.println(ch + " is a consonant");
		break;
	}
	
	
	char th='A';
	switch (th) {
	case 65:
		System.out.println("Hii");
		break;
	case 'B':
		System.out.println("Bye");
		break;
	default:
		System.out.println("ASCII Value");
		break;
	}
		
	}

}
