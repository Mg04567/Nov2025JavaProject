package DynamicArrays;

import java.util.ArrayList;

public class ArrayListoncept {

	public static void main(String[] args) {
		ArrayList ar=new ArrayList();  //Initialising an Arraylist ....object creted for Arraylist, VC=10
		System.out.println(ar.size());  //Pc=0 VC=10
		
		ar.add(100);   //0th index   VC=9, PC=1
		ar.add(200);
		
		System.out.println(ar.size());   //gives the size of the array
		
		ar.add(300);
		ar.add(400);
		
		System.out.println(ar.get(0));   //Displays the array value in that index
		
		//System.out.println(ar.get(4));   //Gives IndexOurOfBound error when the index of the array is not specified.
		
       //ar.add(5, 600);    //Here 4th position is not filled, Hence we get IOB error.
		System.out.println(ar);
		System.out.println(ar.size());
		
		ar.add(0, 10);
		
		System.out.println(ar);  //10 gets added to 0 position and 100 gets shifte to 2nd position
		System.out.println(ar.size());
		
		ar.set(0, 20);   //This modifies the array value in 0 position
		
		System.out.println(ar.size());
		System.out.println(ar);
		
		ar.remove(0);    //Removes the 0th position value in the Array.
		
		ar.removeAll(ar);  //This removes the entire array with all its values.
		
		System.out.println(ar.size());
		System.out.println(ar);
		
		ar.add(12.33);			//Any values of any data types can be added to the array
		ar.add("data");
		ar.add(25);
		
		System.out.println(ar.size());
		System.out.println(ar);
		
		String test="testing";
		int test1=test.toUpperCase().trim().length();
		System.out.println(test1);
	}

}
