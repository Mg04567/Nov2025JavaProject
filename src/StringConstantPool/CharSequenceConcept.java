package StringConstantPool;

import java.util.Arrays;

public class CharSequenceConcept {
	
	public static void sendKeys(CharSequence... data) {
		//System.out.println(data);
		System.out.println(Arrays.toString(data));   //this displays the data in the form of an array.
	}

	public static void main(String[] args) {
		
		String data="Shilpa";
		StringBuilder sb=new StringBuilder("Automation"); //Call by reference....sb will be passed to data nw and Automation will be displayed now.
		StringBuffer sb1=new StringBuffer("Labs"); //sb1 will be passed to data here
		sendKeys(data,sb,sb1);   //sendkeys is an array now 
		
	}

}
