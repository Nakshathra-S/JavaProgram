package Stringpackages;
import java.util.*;
import java.util.regex.*;

public class RegularExpression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s= "Hello12345";
		Pattern p = Pattern.compile("[0-9]+");  //storing pattern  
		Matcher m= p.matcher(s);               //searching pattern
		if(m.find()) {
			System.out.println("Number found : " + m.group());
		}
		
		
		
		
		

	}

}
