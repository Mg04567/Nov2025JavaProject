package javasessions;

public class NestedLoops {

	public static void main(String[] args) {
		for (int i = 0; i <= 9; i++) {
			for (int j = 0; j <= 9; j++) {
				System.out.print(i + "" + j + " ");
			}
			System.out.println();
		}

		System.out.println("==========================");

		for (int l = 0; l <= 5; l++) { // l=0
			for (int m = 0; m <= 5; m++) { // m=0 ,1
				for (int n = 0; n <= 5; n++) { // n=0, 1,2,3,4,5
					System.out.print(l + "" + m + "" + n + " ");
				}
				System.out.println();
			}
			System.out.println();
		}

	}

}
