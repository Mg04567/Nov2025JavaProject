package OOP_Inheritance;

public class CarTest {

	public static void main(String[] args) {
		BMW b1=new BMW();
		b1.start();  //Here the start method of BMW child lass is called , no inheritance happens
					//as both parent and child have the same class.
					//Overridden method
		b1.stop();      //Inherited method
		b1.autoparking(); //Individual method
		b1.refuel();    //Inherited method
	b1.engine();  //Grandparent property  ....once overridden grandchild method will be called.
	b1.parts();   //Final method can be inherited.	
	BMW.billing();  //Overridden method.
	//b1.payment();  Private methods cannot be inherited.
	b1.test(10);	
	System.out.println(b1.minspeed); //Variables from parent class also an be inherited.
									//If child also has the same variable but with different value then child
									//class method will be called.
	
	b1.dashboard();
	
	System.out.println("==============");
	
	Car c1=new Car();
	c1.start();
	c1.stop();
	c1.refuel();
			//autoparking method cannot be accessed as it is a child method 
	c1.engine(); //Parent property
	Car.billing();
	
System.out.println(" Audi==============");
	
	Audi a1=new Audi();
	a1.start();			//Inherited 
	a1.stop();			//Inherited
	a1.refuel();		//Inherited
	a1.theftsafety();  //Individual method  (The other child class methods cannot be accessed)
	a1.engine();  //grandparent property, since car class has overridden method hence car method will be called.
	Audi.billing();  //Static method from Parent can be inherited.
	a1.parts();   //Private methods can be inherited.
	
	System.out.println("Car ==============");
	
	Car c2=new BMW();
	c2.stop();    //car methods
	c2.start();	  //BMW overridden methods
	c2.refuel();  //car methods
	c2.engine();  //BMW overridden methods
	
	System.out.println("==============");
	
	//BMW b2=(BMW) new Car();   //Narrowing hence BMW has to be typecasted
	
	//Audi a2=new BMW();  //Child to child casting also doesnt work.
	
	
	Vehicle v2=new BMW();
	
	v2.engine();
	
	System.out.println("==============");
	
	Vehicle v3=new Car();
	v3.engine();
	
	}
}