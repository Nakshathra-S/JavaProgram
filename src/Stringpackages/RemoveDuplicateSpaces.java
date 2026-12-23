package Stringpackages;
import java.util.*;

public class RemoveDuplicateSpaces {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Hello  world  ";
		System.out.println(s.replaceAll("\\S+" , ""));
	}

}
