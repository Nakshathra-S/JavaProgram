package TaskPackage;

public class HighestAndLowestMarks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int marks[] = {90,65,25,98,56,62,48,87};
		
		int high=marks[0];
		int low=marks[0];
		
		for(int i=0;i<marks.length;i++) {
			if(marks[i] >high) {
				high=marks[i];
			}
			if(marks[i]<low) {
				low=marks[i];
			}
		}
		System.out.println("Highest mark: " + high);
		System.out.println("Lowest mark: " + low);
		

	}

}
