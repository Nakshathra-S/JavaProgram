package TaskPackage;

public class FindPercentageOfmarksAboveSeventyFive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int m[] = {98,91,85,74,66,56,28};
		
		int percent=0;
		
		int count=0;
		
		for(int i=0;i<m.length;i++) {
			if(m[i] >75) {
				count++;		
			}
		}
		
		percent=(count*100) / m.length;
		
		System.out.println("percentage : " + percent + "%");

	}

}
