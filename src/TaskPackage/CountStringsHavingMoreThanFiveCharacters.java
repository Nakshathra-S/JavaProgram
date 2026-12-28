package TaskPackage;

public class CountStringsHavingMoreThanFiveCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Windows linux Java Sql C";
		
		String s1[] = s.split(" ");
		
		int count=0;
		
		for(int i=0;i<s1.length;i++) {
			
			if(s1[i].length() > 5) {
				count++;
			}
		}
		System.out.println("count: " + count);

	}

}
