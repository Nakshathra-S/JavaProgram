package TaskPackage;

public class SearchForAParticularString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "java Sql python c";
		s=s.toLowerCase();
		
		String s1[] = s.split(" ");
		
		boolean found=false;
		
		for(int i=0;i<s1.length;i++) {
			if(s1[i].equals("sql")) {
				found=true;
			}
		}
		if(found) {
			System.out.println("found");
		}
		else {
			System.out.println("Not Found");
		}
		

	}

}
