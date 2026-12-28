package TaskPackage;

public class CountStudentsWhoScoredAboveFifty {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int marks[] = {87,56,95,41,25,18,65,35};
		
		int count=0;
		
		for(int i=0;i<marks.length;i++) {
			if(marks[i] > 50) {
				count++;
			}
		}
		System.out.println("Scored 50 above count: " + count);
		

	}

}
