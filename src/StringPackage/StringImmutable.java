package StringPackage;

public class StringImmutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*String s="Programming";

		//s=s.concat(" World");  //does not directly change the original string(s.concat())
		//System.out.println(s);
		
		System.out.println("length: " + s.length());       //length of a string
		
		System.out.println("Single char: " + s.charAt(0));     //To access single character from the string
		
		System.out.println("SubString: " + s.substring(3));    //To get substring from the string
		
		System.out.println("SubString range: " + s.substring(0,7));  //to get substring using ranges
	    
		System.out.println("index: " + s.indexOf('m'));        //to find character index
		*/
		
		String s1="Java,Python,C,Sql";
		String arr[]=s1.split(",");
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		
		
		
		
	}
	

}
