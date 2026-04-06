package javasessions;

public class TypeCasting {

	public static void main(String[] args) {
		byte b=10;
		int i= b;
		short s=b;
		long l=b;
		double d=b;
		System.out.println(d);// Wideninng for double .0 will be added.
		System.out.println(l);//Widening
		

		int g=200;
		byte h=(byte)g;
		System.out.println(h); //O/p will be -56, loss of data is Narrowing
		
		short t=(short) g;
		System.out.println(t);
		
		long l1=g;  //widening
		
		int g1=50000;
		short t1=(short)g1;   //casting has to be done because short value is b/w -32768 to +32767
		
		System.out.println(t1); 
		
		int t2=50000;
		byte b1=(byte)t2;
		System.out.println(b1);
		
		long k=900090999L;
		byte a=(byte) k;
		System.out.println(a);//Narrowing doesnt work here
		
		int t3=1000;
		float f=t3;
		
		System.out.println(f);//O/P will be 1000.0 ====> Widening
		
		
		double f2=12.33;
		byte b3=(byte) f2;
		System.out.println(b3);//Itll be rounded off to 12, not data loss but byte cannot hold . values
		
		long l2=40000;
		float f3=l2;
		System.out.println(f3);// Here point will be taken for float
		
		byte x1=100;
		byte x2=120;
		//byte x3=(byte) (x1+x2); //For byte and short this will not work because the value can change anytime
		int x4=x1+x2;							
		System.out.println("Valu of x3 is"  +x4); // Data loss will happen
		
		
		short c1=10;
		short c2=200;
		int c3=c1+c2;
		long c4=c1+c2;		//Widening
		float c5=c1+c2;		//Widening
		double c6=c1+c2;     //Widening
		
		System.out.println(c6);
		
		System.out.println(10+100); ///This is always considered as Integer.
		
		char ch='a';   //ASCII value of a is 97
		int i2=ch;
		System.out.println(i2);
		
		char ch1='a'; 
		short s3=(short) ch1;    //Narrowing so typecasting 
		System.out.println("o/p is " + ch1);
		
		byte b4=(byte) ch1;
		System.out.println(b4);
		
		byte vc=65;
		char cv=(char) vc;
		System.out.println(cv);
		
		byte ex=97;
		char ch2= (char) ex;
		System.out.println(ch2);
		
		int m=11;
		int j=m++ + ++m;
		System.out.println(j);
	}

}
