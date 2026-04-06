package javasessions;

import java.util.Arrays;

public class TwoDimArray {

	public static void main(String[] args) {
		int num[][]=new int[4][4];
		num[0][0]=10;
		num[0][1]=20;
		num[0][2]=30;
		num[0][3]=40;
	System.out.println(Arrays.deepToString(num));
	
	System.out.println(num.length); //This will give length of the array.
	
	System.out.println("2d Array literals=======================");
	
	int numbers[][]= {
			{3,4,5,6},
			{4,5,6,7},
			{1,2,3,4}
	};
	
	System.out.println(Arrays.deepToString(numbers));
	
	System.out.println(numbers.length);
	
	for (int i = 0; i < numbers.length; i++) {
		for (int j = 0; j<numbers[i].length; j++) {
		System.out.print(numbers[i][j] + " ");	
		}
		System.out.println();
	}
	
	System.out.println("For each loop=======================");
	
	for(int row[]: numbers) {
		for(int col : row) {
			System.out.print(col + " ");
		}
		System.out.println();
	}
	
	System.out.println("Object Literals=======================");
	
	Object UserData[][]= {
			{"Omkar", "automation","908987877","om@123" ,true},
			{"vijay","kumar","8878798797","vij@gmail.om", true},
			{"anu","auto","989876786","auto@yahoo.om", false}
			};
	System.out.println(Arrays.deepToString(UserData));
	
	for(Object row[] : UserData) {
		for(Object col : row) {
			System.out.print(col + " ");
		}
		System.out.println();
	}
	

	}
}
