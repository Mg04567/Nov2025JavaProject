package FuntionsConcept;

public class MetOverloading {

	public void test(int a) {
	
	}
	
	public int test(int a , int b) {  //Method overloading csn also return.
	return 10;
	
	}
	
	public void test(String s, int d) {
		
	}
	
	public void test(int d, String s, int e) {
		
	}
	// ecomm app
	public void login(String un, String pw) {
		
	}
	
	public void login(String un, String pw,int otp, String role ) {
		
	}
	
	public void login(String un, String pw, int otp) {
		
	}
	
	public void login() {
		
	}
	
	// Search in ecom app
	
	public void search() {
		
	}
	
	public void search(String productname) {
		
	}
	
	public void search(String productname , int price) {
		
	}
	
	//Uber Bookng
	
	public void booking() {
		
	}
	
	public void booking(String stpoint, String endpoint) {
		
	}
	
	public void booking(String stpoint, String endpoint, String cartype) {
		
	}
	
	public void booking(String stpoint, String endpoint,String cartype,int passengers ) {
		
	}

	public static void main(String[] args) {
		
		MetOverloading m=new MetOverloading();
		m.test(10);

	}
}

