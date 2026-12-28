package TaskPackage;

public class RemoveDuplicateString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Java python C Java Sql C ";
		s=s.toLowerCase();
		int count=0;
		
		String s1[] = s.split(" ");
		String s2="";
		
		for(int i=0;i<s1.length;i++) {
			count=0;
			for(int j=0;j<i;j++) {
				if(s1[i].equals(s1[j])) {
					count++;
					break;
				}
			}
			if(count == 0) {
				s2 += s1[i];
			}
		}
		System.out.println(s2);

	}

}
