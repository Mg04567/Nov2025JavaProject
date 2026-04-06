package OOP_Interface;

public class TestHospital {

	public static void main(String[] args) {
		FortisHospital fs=new FortisHospital();
		fs.cardioservices();
		fs.ENTServices();
		fs.gynaeServices();
		fs.medicalTraining();
		fs.neuroServices();
		fs.OncoServices();
		fs.OPDServices();
		fs.pediaservices();
		fs.physioservices();
		fs.medicalNews();
		fs.medicalRnD();
		fs.emergencyService();
		fs.covidVaccination();
		  //from fortis hospital child
		
		
		//TopCasting can be done here: child class object can always be referred 
			//by the Parent interface reference variable.
		
		System.out.println(USMedical.min_fee);
		System.out.println(FortisHospital.min_fee);
		
		//USMedical.min_fee=300;=======>variables cannot be reassigned as they are static and
				//final in nature.	
		
		
		System.out.println("===================");
		USMedical us=new FortisHospital();
		USMedical.billing();
		//fs.billing();  ..The billing static method cannot be accessed using the Child class name
					//only the static variables can be accessed using the child class name
					//Bug in JAVA and restrictions applied.
		
		//USMedical.billing();
		FortisHospital.billing();
		us.training();
		fs.training();
		
		us.pediaservices();
		us.cardioservices();
		us.physioservices();
		us.emergencyService();
		us.covidVaccination();
		
		
		System.out.println("===================");
		
		UKMedical uk=new FortisHospital();
		uk.ENTServices();
		uk.neuroServices();
		uk.emergencyService();
		uk.covidVaccination();
		
		System.out.println("===================");
		
		IndianMedical in=new FortisHospital();
		in.gynaeServices();
		in.OncoServices();
		in.OncoServices();
		in.covidVaccination();
		
		System.out.println("  Fortis Clinic===================");
		
		FortisHospitaClinic fc=new FortisHospitaClinic();
		FortisHospital fs1=new FortisHospitaClinic();
		
		fc.OPD();  //Individual method
		fs.cardioservices();//Inherited method.
		fs.ENTServices();  //Overridden method ...parent method is displayed here.
		fc.ENTServices(); //Overridden method
		fs1.neuroServices(); //Once we topcast then we can display the child class methods
		fc.neuroServices();  //Overridden method
		fs.neuroServices();		//Parent method
		FortisHospital.billing();   //Static methods
		FortisHospitaClinic.billing();
		fs.covidVaccination();
		fs1.covidVaccination();
	}

}
