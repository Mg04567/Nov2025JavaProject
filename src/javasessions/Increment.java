package javasessions;

public class Increment {

	public static void main(String[] args) {
		int p=10;
		System.out.println(p++);   //This will give 10
		System.out.println(p);     //Incremented value will be assigned to p and will be 11
	
	int x=10;
	int y=x++;
	
	System.out.println(y);
	System.out.println(x);
	
	int c=-99;
	int d=c++;
	System.out.println(c);  //O/P will be -98
	System.out.println(d);  // -99
	
	//Pre Increment:
	
	int t=-99;
	int r= ++t;
	System.out.println(t);   //O/p  -98
	System.out.println(r);		//o/p -98
	
	int m=1;
	int n= ++m;
	System.out.println(m);    //O/p   2
	System.out.println(n);		//O/p 2
	
	int u=-999;
	int v= ++u;
	System.out.println(u);
	System.out.println(v);
	
	int e=10;
	System.out.println(++e);
	System.out.println(e);
	
	
	}

}
