package MapConcept;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapConcept {

	public static void main(String[] args) {
		
//	Ex:  Name :Mac Pro
//	     Price: 25,000
//	     Stock: Available

		
		HashMap<String, Integer> empmap=new HashMap<String, Integer>();   //Again we have to provide Generics here.
		
		empmap.put("Tom", 10);
		empmap.put("Vijay",20);
		empmap.put("Peter", 30);
		empmap.put("Anu", 40);
		empmap.put(null, 50);
		empmap.put("Vishaka", 60);
		empmap.put("Priya", 70);
		empmap.put(null, 70);  //Only one null value will  be fetched, and the output will not be order based.
		
		System.out.println(empmap.get("Tom"));
		System.out.println(empmap.get(null));
		System.out.println(empmap);
		
		HashMap<String, Object> productMap=new HashMap<String, Object> ();
		productMap.put("name", "MacBook Pro");
		productMap.put("price", 25000);
		productMap.put("stock", "instock");
		
		System.out.println("===========");
		
		LinkedHashMap<String, Integer> datamap=new LinkedHashMap<String, Integer>();
		datamap.put("Raj", 25000);
		datamap.put("Anil", 15000);
		datamap.put("Manu", 35000);
		datamap.put("Priya", 10000);
		datamap.put("Geeta", 5000);
		datamap.put(null, 25000);
		datamap.put(null, 45000);
		
		System.out.println(datamap);  //This will provie an order based list.
		System.out.println("===========");
		
		TreeMap<String, Integer> newmap=new TreeMap<String, Integer>();
		newmap.put("Tom", 25000);
		newmap.put("Suraj", 15000);
		newmap.put("Sreya", 35000);
		newmap.put("Manu", 10000);
		newmap.put("Geeta", 5000);   //Tree map sorts the keys and gives the output.But null values are not allowed.
		
		System.out.println(newmap);
		
		System.out.println("==============");
		
		Map<String, ArrayList< Object>> emp=new HashMap<String, ArrayList< Object>>(); 
		ArrayList<Object> tomlist= new ArrayList<Object>() ;
		tomlist.add("Tom");
		tomlist.add(32);
		tomlist.add(22.55);
		tomlist.add(true);
		tomlist.add('m');
		//System.out.println(tomlist);
		
		emp.put("Tom", tomlist);
		System.out.println(emp.get("Tom"));
		
		ArrayList<Object> peterlist= new ArrayList<Object>() ;
		peterlist.add("Peter");
		peterlist.add(25);
		peterlist.add(12.55);
		peterlist.add(true);
		peterlist.add('m');
		
		emp.put("Peter", peterlist);
		System.out.println(emp.get("Peter").get(1));
		//System.out.println(peterlist);
		
	}

}
