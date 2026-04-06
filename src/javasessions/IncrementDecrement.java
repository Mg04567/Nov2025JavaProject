package javasessions;

public class IncrementDecrement {

	public static void main(String[] args) {
		int i=11;
		int j=i++ + ++i;   //First j will be assigned 11, now i will become i++(12)
	System.out.println(j);	// +  (++i) is 13 as i will be 12, so 11+13=24

	int a=11;
	int b=22;
	int c=a + b + a++ + b++ + ++a + ++b; //int c=11+22+11+22+13+24=71
	System.out.println(a);	//13		current a(post increment)=12 (++a =13)
	System.out.println(b);	//24		current b(post increment)=23 (++b =24)
	System.out.println(c);  //103
	
	
	//int m=0;
	//int n= m++ - --m + ++m - m--;  //n=0 - 0 + 1 - 1= 0
	//System.out.println(m);  //m=1 (m++) ,m=0 (--m) , m=1 (++m) , m=0(m--)
	//System.out.println(n); // n=0
	
	int d=1;
	int e =2;
	int f= --e - ++d + ++e - --d;   //1 - 2 + 2 - 1 = 0
	System.out.println(d);     // d=2 (++d)  ,d=1(--d) ==> 1
	System.out.println(e);     //e= 1( --e)  , e=2(++e) ==> 2
	System.out.println(f);//   0
	
	
	int m=0  , n=0;
	int p= --m * --n * n-- * m--; // -1 * -1 * -1 * -1= 1
	
	System.out.println(m);  // m= -1 (--m) , m=-1-1=-2 (m--)
	System.out.println(n);  // n=-1 (--n) , n= -1-1=-2 (n--)
	System.out.println(p);  //1
	}

	
}
