package FuntionsConcept;

public class User {

	public static void main(String[] args) {
//		WAF: To fetch marks of the students
//		function name:  getStudentMarks()
//		Parameters===> studentName (String)
//		return ====>marks(int)
		User s1=new User();
			int u1=s1.getStudentMarks("Manoj");
			System.out.println(u1 );
		
			if(u1>=10 && u1<=100) {
				System.out.println("Print marks sheet");
			}
			
			int u2=s1.getMarks("snehal");
			System.out.println(u2);
		}
	

	public int getStudentMarks(String studentName ) {
		
		System.out.println("Marks for students:" + studentName);
		if(studentName.equals("Neha")) {
			return 90;
		}
		
			else if(studentName.equals("Priya")) {
				return 80;
		}
		
		else if(studentName.equals("Asha")) {
			return 60;
			}
		else if(studentName.equals("Manoj")) {
			return 5;
		}
		else {
			System.out.println("Student not found: " + studentName);
			return 0;
			
		}
	}
	
	public int getMarks(String studentName) {	
		System.out.println("Student name is: " +studentName);
		switch (studentName.trim().toLowerCase()) {
		
		case "snehal":
			return 90;  //No need of break as this statement already has return with value.
		case "Vijay":
			return 80;
		case "Asha":
			return 70;	
		case "Manoj":
			return 60;	
		
			default:
				System.out.println("Student not found" + studentName);
			return 0;
		}
		
			
		
		
	}
}
