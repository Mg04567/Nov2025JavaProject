package ClassConepts;

public class ClassOne {
	String name;
	String Licensenunmber;
	double price;
	String Chasisnumber;
	String colour;
	String model;
	//static int wheels=5;  //Here once the value is changed all values related to thhis
							//will be changed .Hence to avoid this we an use Final keyword.
final static int wheels=5;

	public static void main(String[] args) {
	ClassOne c1=new ClassOne();
	c1.name="BMW";
	c1.Licensenunmber="BMW12121 ";
	c1.colour="Black ";
	c1.price=50.55;
	c1.Chasisnumber=" BMWH12121";
	
	//c1.wheels=5;  //Gives a waring as this is not a good way to call static variables.
	      //Since c1 refernce is in Stak memory and static is defined in the  CMA, so it has to be acessed from stak to CMA and hence gives warning. 
	System.out.println(c1.Chasisnumber + " " + c1.colour);
	System.out.println(ClassOne.wheels); //we can call the static properties using the Class name.
	 
	System.out.println(wheels);  // not a good practice 
	
	System.out.println("====================");
	
	ClassOne c2=new ClassOne();
	c2.name="AUDI";
	c2.Licensenunmber="AUDI12121 ";
	c2.colour="Black ";
	c2.price=52.55;
	c2.Chasisnumber=" AUDIH12121";
	System.out.println(ClassOne.wheels);
	
	final int days=7;          //Here days will always be fixed and should not be changed.
								//Hence we have to change days to final
	int salary=days *100;
	System.out.println(salary);
	
		}

	
}
