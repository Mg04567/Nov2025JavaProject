package OOP_Interface;

public class FortisHospitaClinic extends FortisHospital{

	public void OPD() {
	System.out.println("FC------OPD");	
	}
	
	public void payment() {
	System.out.println("FC------payment");	
	}
	
	public void ENTServices() {
		System.out.println("FC---ENTservices");
	}
	
	public void neuroServices() {
		System.out.println("FC---neuroservices");
	}
	
	public static void billing() {  //This acts as a separate individual method.
		System.out.println("FC -- Billing");
	}
	
}
