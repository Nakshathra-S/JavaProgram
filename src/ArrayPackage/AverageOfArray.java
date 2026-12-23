package ArrayPackage;

public class AverageOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {10,20,30,40};
		int sum=0;
		int avg;
		int n=arr.length;
		
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		avg=sum/n;
		
		System.out.println("average: " + avg);
	}

}
