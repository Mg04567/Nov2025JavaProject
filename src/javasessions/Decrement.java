package javasessions;

public class Decrement {

	public static void main(String[] args) {
		
		//Post Decrement
		int s=10;   
		int j=s--;
		System.out.println(s);   //O/P  9
		System.out.println(j);	 //olp  10

		int m=-89;
		int n= m--;
		System.out.println(m);		//O/P -90
		
		System.out.println(n);    //O/P -89
		
		int totalAmount=500;
		System.out.println(totalAmount--);  //500
		System.out.println(totalAmount);    //499
	
	
	//Pre Decrement:
		
		int billing=-9000;
		System.out.println(--billing);  //-9001
		System.out.println(billing);	//-9001
	
	
	
	
	
	
	
	
	
	}
	

}
