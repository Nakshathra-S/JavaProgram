package Stringpackages;

import java.util.regex.Pattern;

public class RemoveSpecialCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Hello@123#Java!";
		String result=s.replaceAll("[^a-zA-z0-9]" , "");
		System.out.println(result);
		

	}

}
