package OOP_Interface;

public class MaxHospital extends Medical implements USMedical,IndianMedical{

	@Override
	public void covidVaccination() {
		System.out.println("MH---covidVaccination");		
	}

	@Override
	public void gynaeServices() {
		System.out.println("MH---gynaeServices");
		
	}

	@Override
	public void OncoServices() {
		System.out.println("MH---OncoServices");
		
	}

	@Override
	public void pediaservices() {
		System.out.println("MH---pediaservices");
		
	}

	@Override
	public void cardioservices() {
		System.out.println("MH---cardioservices");
		
	}

	@Override
	public void physioservices() {
		System.out.println("MH---physioservices");
		
	}

	@Override
	public void emergencyService() {
		System.out.println("MH---emergencyService");
		
	}

	
	
}
