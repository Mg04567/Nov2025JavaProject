package OOP_Interface;



public interface USMedical extends WHO {

	int min_fee=200;
	
	public void pediaservices();
	
	
	public void cardioservices();
	
	public void physioservices();
	
	public void emergencyService();
	
//	Two major changes after JDK 1.8: These are non mandatory:
//		1.Static methods with method body is allowed in Interface....static methods 
//		are never a part of OOP oncepts.They have  to be called
//		using the Interface Name.	

	public static void billing() {
		System.out.println("US -- Billing");
	}
	
//	2.Default methods can be used which is non static and only allowed in Interfaces.
	
	default void training() {
		System.out.println("US----training");
	}
}	
