package javasessions;

import java.util.Arrays;

public class ArrayExamples {

	public static void main(String[] args) {
		System.out.println("Array examples 1 OneDimension=======================");
		int arr[]=new int[2];
		arr[0]=10;
		arr[1]=20;

		System.out.println(Arrays.toString(arr));
		System.out.println(arr.length);

		for (int i = 0; i <=arr.length-1; i++) {
			System.out.println(arr[i]);
		}
		
		for(int mn : arr) {
			System.out.println(mn);
		}

		System.out.println("Array examples 2 TwoDimension=======================");
		int b[][]=new int[3][3];
			b[0][0]=10;
			b[1][1]=20;
			b[2][2]=30;
			
			System.out.println(Arrays.deepToString(b));
			System.out.println(b.length);
			for (int m = 0; m < b.length; m++) {
				for (int n = 0; n < b.length; n++) {
					System.out.print(b[m][n] + " ");
				}
				System.out.println();
			}
			System.out.println(" For each loop============");
			for(int p[] : b) {
				for(int q :p) {
					System.out.print(q + " ");
				}
				System.out.println();
			}

			//ARRAY LITERALS
			
		System.out.println("Array examples 3 Array Literals=======================");
		
		int ab[]= {40,50,60,70};   //Data with the same data type 
		System.out.println(Arrays.toString(ab));
		
		for (int i = 0; i <=ab.length-1; i++) {
			System.out.println(ab[i]);
		}
		System.out.println(" For each loop============");
		for(int newab : ab) {
			System.out.println(newab);
		}
		
		System.out.println("Array examples 3 Array Literals for 2 Dimension Array=======================");
	
	String emp[][]= {
			{"Anil","Geetha","Rita","Riya"},
			{"Ashok","Anand","Manoj","Deepak"},
			{"Bhanu","Prakash","Arun","AB"}
			
	};
	
	System.out.println(Arrays.deepToString(emp));
	System.out.println(emp.length);
	for (int  c= 0;  c< emp.length; c++) {
		 for (int d = 0; d < emp[c].length; d++) {
			System.out.print(emp[c][d] + " ");
		}
		 System.out.println();
	}
	for(String e[] : emp) {
		for(String f : e) {
			System.out.print(f);
		}
		System.out.println();
	}
	
	System.out.println("Array examples 4 Object Literals=======================");
	
	//Object xyz[]={"Anand", 32,45000, true, "9897767676" };
	
	Object xyz[]=new Object[5];
	xyz[0]="Anand";
	xyz[1]=32;
	xyz[2]=45000;
	xyz[3]=true;
	xyz[4]="9897767676";
	
	System.out.println(Arrays.toString(xyz));
	System.out.println(xyz.length);
	
	for (int m = 0; m < xyz.length; m++) {
	
	}
	
	System.out.println("For each loop============");
	
	for(Object n : xyz) {
		System.out.println(n);
	}
	
	System.out.println("Array examples 4 Object Literals 2D Array=======================");
	
	Object userData[][]= {
			{"Omkar","automation", "om@gmail.com","9098899898",true},
			{"Vijay","auto","vijay@gmail.com","9065699898",true},
			{"Anu","sharma","aun@gmail.com","9898988778", false}
			};
	System.out.println(Arrays.deepToString(userData));
	
	for (int g = 0; g < userData.length; g++) {
		for (int h = 0; h < userData.length; h++) {
			System.out.print(userData[g][h]  +  " " + " ");
		}
		System.out.println();
	}
	
	System.out.print("For each loop============");
	System.out.println();
	
	System.out.println(Arrays.deepToString(userData));
	
	for(Object user[] : userData) {
		for(Object user1 : user) {
			System.out.print(user1 + " ");
		}
		System.out.println();
	}
	}
	}
	
	
	
	


