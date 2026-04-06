package OOP_Interface;

public class FortisHospital extends Medical implements USMedical,UKMedical,IndianMedical{

	//FortisHospital is the child of the Parent Interfaces USMedical, UKMedical, IndianMedicine
	//Hence it is the class responsibility to implements or Override all the methods of the Interfaces.
		
	
	@Override
	public void pediaservices() {
	System.out.println("FH---Pediaservices");	
	}

	@Override
	public void cardioservices() {
		System.out.println("FH---Cardioservices");	
	}

	@Override
	public void physioservices() {
		System.out.println("FH---Physioservices");	
	}

	@Override
	public void gynaeServices() {
		System.out.println("FH---gynaeservices");	
	}

	@Override
	public void OncoServices() {
		System.out.println("FH---Oncoservices");
	}

	@Override
	public void ENTServices() {
		System.out.println("FH---ENTservices");
	}

	@Override
	public void neuroServices() {
		System.out.println("FH---neuroservices");
	}
	
	@Override
	public void emergencyService() {
		System.out.println("FH---emergencyservices");
		
	}
	
	public static void billing() {  //This acts as a separate individual method.
		System.out.println("FH -- Billing");
	}
	
	
	//Individual Methods:
	
	public void medicalTraining() {
		System.out.println("Medical Training");
	}
	
	public void OPDServices() {
		System.out.println("OPDServices");
	}

	//WHO
	
	@Override
	public void covidVaccination() {
		System.out.println("FH ---covidVaccination");
		
	}

	
	
}
