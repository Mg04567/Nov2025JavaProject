package FuntionsConcept;

public class MainMethodOverloading {

	
	public static void main(int a) {
		System.out.println(a);
	}
	
	public static void main(int a, int b) {
		System.out.println(a+b); 
	}
	public static void main(String[] args) {
		
System.out.println("main");
MainMethodOverloading.main(10);
	}

}
