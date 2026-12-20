package ArrayPackage;

public class InterchangeOfRowsColumns {
	
	public static void main(String[] args) {
		
		int arr[][] = {{1,2,3},{4,5,6}};
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(arr[i][j]);
			}
			System.out.println();
		}
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
				int temp[][] = arr[i][j];
				arr[i][j] = arr[j][i];
				arr[j][i] = temp[][];
			}
		}
		
		
		
		
	}
	
	

}
