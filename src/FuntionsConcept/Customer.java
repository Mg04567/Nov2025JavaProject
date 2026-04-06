package FuntionsConcept;

import java.util.Arrays;

public class Customer {
	
	
	//AC: Get cart details with all the products
	//Funtion Name: getCartdetails (String custName)
	//return : String[] ---> array of products.

	public String[] getCartdetails(String custName) {
		System.out.println(" Getting cart details for custname"  + custName);
		
		
		if (custName.equals("Snehal")) {
			//mobile , tv, shoes tshirt
			
			String product[]= {"mobile","tv","shoes" ,"tshirt"};
			return product;
			}
		else if(custName.equals("Arun")) {
			String product[]= {"mobile","tv"};
			return product;
		}
		else if(custName.equals("Anu")) {
				String product[]= {"keyboard"};	
				return product;
		}
		else {
				System.out.println("Customer not found: "  + custName);
				return null;   //null is the default value of the array[]
				}
		
	}
	
	public String[] getCart(String custname) {
		System.out.println("Get cart details for cust: "  + custname);
		switch (custname) {
		case "Snehal":
			String cart[]= {"notebook","keys","sarees","tv"};
			return cart;
			
		case "Anu":
			String cart1[]= {"notebook","keys"};
			return cart1;
			
		case "Harish":
			String cart2[]= {"notebook","keys","sarees","tv","switches"};
			return cart2;

		default:
			System.out.println("Customer not found: "  + custname);
			return null; 
			
		}}
	
	
	
	public static void main(String[] args) {
		Customer c1=new Customer();
		String result[]=c1.getCartdetails("Anu");
		System.out.println(Arrays.toString(result));
System.out.println("cart length: " + result.length);
  
String res[]=c1.getCart("Harish");
   System.out.println(Arrays.toString(res));
   System.out.println(res.length);
}
}