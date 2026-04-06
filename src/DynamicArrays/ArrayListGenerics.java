package DynamicArrays;

import java.util.ArrayList;

public class ArrayListGenerics {

	public static void main(String[] args) {
		ArrayList<String> ar = new ArrayList<String>();  //Here we have use String Generic method, PC=0 VC=10
		ar.add("Tom");
		ar.add("Vijay");
		ar.add("Ravi");
		ar.add("Peter");
		ar.add("Pooja");
		
		System.out.println(ar);
		
		for (int i = 0; i < ar.size()-1; i++) {
			System.out.println(ar.get(i));
			
		}
		
		for (String m : ar) {
			System.out.println(m);
		}
		
		ArrayList<Integer> marksList=new ArrayList<Integer>();
		marksList.add(200);
		marksList.add(500);
		marksList.add(2, 300);
		System.out.println(marksList);
		
		
		//emp data : string name, int age , double salary, isative, char
		ArrayList<Object>empList=new ArrayList<Object>();
		empList.add("Tom");
		empList.add(20.22);
		empList.add(30);
		empList.add(true);
		empList.add('m');
		empList.add(marksList);  //Here we an merge two arrays by using add methhod
		empList.trimToSize();
		empList.ensureCapacity(6);   //Here the virtual capacity can be changed as per our choice.
		
		System.out.println("==========");
		
		System.out.println(empList);
		
		for (Object n : empList) {
			System.out.println(n); //Logic cannot be written in for each Loop
		}
		System.out.println(empList);

		System.out.println("==========");
		for (int i = 0; i < empList.size()-1; i++) {
			System.out.println(empList.get(i));
			
		}
	}

}
