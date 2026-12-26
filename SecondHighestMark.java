package TaskPackage;

public class SecondHighestMark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int m[] = {98,56,87,45,66,91};
		int max1=m[0];
		int max2=m[1];
		
		for(int i=1;i<m.length;i++) {
			if(m[i] > max1) {
				max2=max1;
				max1=m[i];
			}
			else if(m[i] > max2 && m[i] != max1) {
				max2=m[i];
			}
			
		}

		System.out.println("Second Highest: " + max2);
	}

}
