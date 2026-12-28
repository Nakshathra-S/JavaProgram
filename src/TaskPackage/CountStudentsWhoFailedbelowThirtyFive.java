package TaskPackage;

public class CountStudentsWhoFailedbelowThirtyFive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int marks[] = {95,18,33,48,83,77,28};
		
		int count=0;
		for(int i=0;i<marks.length;i++) {
			if(marks[i] <35) {
				count++;
			}
		}
		System.out.println("Fail Count: " + count);

	}

}
