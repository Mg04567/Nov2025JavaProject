package FuntionsConcept;

public class CallByRef {

	public void pop() {
		System.out.println("pop");
		//CallByRef.rest(null);
	}
	
	
	public static void rest(CallByRef c2) {
		System.out.println("rest");    //If this static method has to call the non static metod
		c2.pop();							//we have to create a new objet here or use object reference
		c2.top();							//from main method.
		
	}
	
	public void top() {
		System.out.println("top");
	}
	
	
	public static void main(String[] args) {
		
		CallByRef c1=new CallByRef();
		c1.pop();
		c1.top();
		
		CallByRef.rest(c1);
	}

}
