package Stringpackages;
import java.util.*;

public class ValidateEmail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter email: ");
		String email=sc.nextLine()
;
		
		if(email.matches("[a-z0-9]@[a-z]\\.[a-z]+{3,}")) {
			System.out.println("Valid email ");
		}
		else {
			System.out.println("Invalid email ");
		}
	}

}
