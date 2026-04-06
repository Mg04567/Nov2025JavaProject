package OOP_Encapsulation;

public class EmpTest {

	public static void main(String[] args) {
		
		Employee e1=new Employee();  //Object reference is done here and getters and setters are used 
									//to access the values.
		e1.setName(null);
		e1.setAge(19);
		e1.setGender('m');
		e1.setSalary(23.34);
		e1.setActive(true);
		
		System.out.println(e1.getName());
		System.out.println(e1.getAge());
		System.out.println(e1.getSalary());
		System.out.println(e1.isActive());
		
		Employee e2=new Employee();   //One more object is created , e2 is outside of the cLass.
		//System.out.println(e2.getName()); 
	}
}