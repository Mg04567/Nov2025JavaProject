package ExceptionHandling;

public class TestData {

	public static void main(String[] args) {
		String data=null;
		if(data==null) {
			throw new MyException("Data not found");  //Throw keyword is used to throw exception of our choice
			
		}
System.out.println(data);
System.out.println("Bye");
	}

}
