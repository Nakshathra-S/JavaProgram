package TaskPackage;

public class FindTheLongestAndShortestString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Java, C, Python, Sql";
		
		String s1[]=s.split(",");
		
		String longest = s1[0];
		String shortest = s1[0];
		
		for(int i=0;i<s1.length;i++) {
			if(s1[i].length() > longest.length()) {
				longest = s1[i];
			}
			
			if(s1[i].length() < shortest.length()) {
				shortest=s1[i];
			}
			
		}
		System.out.println("longest: " + longest);
		System.out.println("Shortest: " + shortest);
		

	}

}
