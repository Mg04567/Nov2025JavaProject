package OOP_Encapsulation;

public class Company {
	
	
	private String name;
	private int empCount;
	private String hq;
	private double shareprice;
	
	public Company(String name) {
		this(name, "LA");   //calling another constructor
		this.name=name;

	}
	
	public Company(String name, String hq) {
		this(name,25, hq, 122.50);
		this.name=name;	
		this.hq=hq;
		
	}
	
	public Company(String name,int empCount,String hq,double shareprice) {
		
		this.name=name;	
		this.empCount=empCount;
		this.hq=hq;
		this.shareprice=shareprice;
		
		}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getEmpCount() {
		return empCount;
	}

	public void setEmpCount(int empCount) {
		this.empCount = empCount;
	}

	public String getHq() {
		return hq;
	}

	public void setHq(String hq) {
		this.hq = hq;
	}

	public double getShareprice() {
		return shareprice;
	}

	public void setShareprice(double shareprice) {
		this.shareprice = shareprice;
	}
	
	
}

