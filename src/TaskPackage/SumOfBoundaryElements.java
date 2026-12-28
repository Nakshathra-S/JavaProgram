package TaskPackage;

public class SumOfBoundaryElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[][] = {{1,2,3},{4,5,6},{7,8,9}};   //1 2 3 
		                                           //4 5 6 
		int sum=0;                                 //7 8 9 
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
			     if(i == 0 || j == 0 || i == 2 || j == 2) {
					sum=sum+arr[i][j];
				}
				
			}
		}
		System.out.println("Sum of boundary values: " +sum);

	}

}
