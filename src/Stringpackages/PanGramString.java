package Stringpackages;

import java.util.Scanner;
import java.util.*;

public class PanGramString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//the quick brown fox jumps over a lazy dog   (contains all letters)
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Sentences: ");
		String s = sc.nextLine();
		s=s.toLowerCase();
		boolean pangram=true;
		
		for(char ch='a'; ch<='z'; ch++) {
		 	if(s.indexOf(ch)== -1) {        //returns the index of char if not present then index = -1
		 		pangram=false;
		 		break;
		 	}
		}
		if(pangram==true) {
			System.out.println("Pangram");
		}
		else {
			System.out.println("Not a pangram");
		}
		
		
;
	}

}
