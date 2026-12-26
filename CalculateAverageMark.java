package TaskPackage;

public class CalculateAverageMark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int marks[] = {90,65,25,98,56,62,48,87};
		int n=marks.length;
		int sum=0;
		
		for(int i=0;i<marks.length;i++) {
			
			sum = sum+marks[i];
		}
		
		int avg=sum/n;
		System.out.println("Average: " + avg);

	}

}
