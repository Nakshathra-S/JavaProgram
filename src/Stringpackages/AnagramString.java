package Stringpackages;
import java.util.*;

public class AnagramString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="listen";
		String s2="silent";
		
		char a[] = s1.toCharArray();
		char b[] = s2.toCharArray();
		
		Arrays.sort(a);
		Arrays.sort(b);
		
		Arrays.equals(a, b);
		if(Arrays.equals(a, b)) {
			System.out.println("Anagram");
		}
		else {
			System.out.println("Not a Anagram");
		}
		
		

	}

}
