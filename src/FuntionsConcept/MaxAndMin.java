package FuntionsConcept;

//Program to print max and min of three numbers
public class MaxAndMin {
	int a=100;
	int b=200;
	int c=80;
	
	public void Max() {
		
		
		if (a>b && a>c) {
			System.out.println("Greater number is : "  +a);
		} 
		
		else if(b>a && b>c){
			System.out.println("Greater number is : "  +b);
		}

		else {
			System.out.println("Greater number is : "  +c);
		}
	}
	
	public void Min() {
		if (a<b && a<c) {
			System.out.println("Lesser number is :"  +a);
		} 
		
		else if(b<a && b<c){
			System.out.println("Lesser number is :"  +b);
		}

		else {
			System.out.println("Lesser number is :"  +c);
		}
	}
	
	
	public static void main(String[] args) {
		MaxAndMin m1=new MaxAndMin();
		
		m1.Max();
		m1.Min();
	}

}
