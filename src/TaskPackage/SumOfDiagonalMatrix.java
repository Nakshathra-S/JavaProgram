package TaskPackage;

public class SumOfDiagonalMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[][] = {{1,2,3},{4,5,6},{7,8,9}};
		
		int sum=0;
		
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i][i];
		}
		System.out.println("Sum of diagonal values: " + sum);

	}

}
