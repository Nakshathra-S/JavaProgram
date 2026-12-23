package Stringpackages;
import java.util.*;

public class ValidateDOB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		String DOB= sc.nextLine();
		
		if(DOB.matches("[0-9]{1,31} [0-9]{1,12} [0-9]{1,4}")) {
			System.out.println("Valid DOB");
		}
		else {
			System.out.println("Invalid DOB");
		}
		
		

	}

}
