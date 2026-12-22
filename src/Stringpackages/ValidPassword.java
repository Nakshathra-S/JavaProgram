package Stringpackages;
import java.util.*;

public class ValidPassword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter password: ");
		String password=sc.nextLine();
;
		
		if(password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%&^]).{8,}")) {    // ?--->atleast one character(positve look ahead) .--->any character *---->zero or more
			System.out.println("Valid password ");
		}
		else {
			System.out.println("Invalid password ");
		}

	}

}
