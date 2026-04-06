package javasessions;

public class AssignmentTwo {

	public static void main(String[] args) {
		int i=0;
		i=i++ - --i + ++i - i--;
		System.out.println(i);
		
	//0- 0 +1 -1 =0
	//i=i++(0), --i=1-1=0 , ++i=(1+0)=1, i--=1

		boolean b1=true;
	//	b++;  (Boolean values annot be inremented)
		
		System.out.println("------------------- ");
		
		int g=1, j=2, k=3;
		int m = g-- - j-- - k--;    //1 (0)- 2(1) -3 (2)=-4
		System.out.println("g="+g);// 0
		System.out.println("j="+j);//1
		System.out.println("k="+k);//2
		System.out.println("m="+m);
		
		System.out.println("------------------- ");
		
		int a=1, b=2;
		System.out.println(--b - ++a + ++b - --a);// 1 (--b)-2(++a) + 2 (++b) -1(--a)	
		// b=1 a=2 =0
		
		System.out.println("------------------- ");
		
		int x=19, y=29, z=9;
		int u = x-- - y-- - z--;  // 19 (18) - 29 (28) -9 (8)=-19
		
		System.out.println("x="+x);  //18
		System.out.println("y="+y);  //28
		System.out.println("z="+z);  //8
		System.out.println("u="+u);
		
		
		int m1 = 0, n1 = 0;
		int p = --m1 * --n1 * n1-- * m1--;  //-1 * -1 * -1 *-1
		System.out.println(p);  // 1
		
	
		int v=1;
		v = v++ + ++v * --v - v--;  // 1 (2,v++) + 3(++v ,3) * 2 (--v ,2) -2
		System.out.println("v="+v);  //5  //1+3*2-2
		
		System.out.println("------------------- ");
		int ch = 'A';//65
		System.out.println(ch++);//65
		System.out.println(++ch); //67  (ch=66 after ch++)
		
		System.out.println("------------------- ");
		
		double d = 1.5, D = 2.5;
		System.out.println(d++ + ++D);  //1.5 +3.5=5.0
	}

}
