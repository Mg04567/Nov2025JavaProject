package javasessions;

import java.util.Arrays;

public class ArrayLimitations {

	public static void main(String[] args) {
		
Object employee[]=new Object[4];
employee[0]="Girish";
employee[1]='M';
employee[2]=345;
employee[3]=45000;
System.out.println(Arrays.toString(employee));
for(Object ele : employee) {
	System.out.println(ele);
}

for (int i = 0; i <=employee.length-1; i++) {
	System.out.println(employee[i]);
	
}

System.out.println("Array literals==========================================");


int empdata[]= {10,20,30,40,50}; //range 0-4,hi =4 ,li=0 ,length=5
System.out.println(empdata.length);
System.out.println(Arrays.toString(empdata));

for (int i = 0; i <= empdata.length-1; i++) {
	System.out.println(empdata[i]);
	
}

System.out.println("Array literals for each loop==========================================");
for(int emp : empdata) {
	System.out.println(emp);
}
	}

}
