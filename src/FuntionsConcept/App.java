package FuntionsConcept;

public class App {

	public static void t1() {
		System.out.println("t1");
		App.t2();   //static methods are part of same memory CMA...so they can be called directly 
					//or using Class name
	
}
	
	public static void t2() {
	System.out.println("t2");
	App.t3();
	
	}
	
	public static void t3() {
	System.out.println("t3");
	}

	public void m1() {
		System.out.println("m1");
		m2();
	}
	
	public void m2() {
		System.out.println("m2");
		m3();
		
	}
	
	public void m3(){
		System.out.println("m3");
		//m1();  If we dont call m1, Java will create 4 stacks, main method ,m1 m2 and m3 and they will
				//follow the LIFO method.If we add m1(), this will create  a loop stack Stack overflow error
				//will occur.
		App.t1();  //non static methods can use class name to 
	}
	
	public static void main(String[] args) {
		
App a1=new App();
a1.m1();
//App.t1();
	}

}
