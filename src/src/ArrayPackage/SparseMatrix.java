package ArrayPackage;

public class SparseMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[][] = {{0,2,0},{4,0,0}};
		int count=0;
		int rows=2;
		int col=3;
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
				if(arr[i][j] == 0) {
					count++;
				}
			}
		}
		
		for(int i=0;i<rows;i++) {
			for(int j=0;j<col;j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		int sparse = (rows*col)/2;
		
		if(count>sparse) {
			System.out.println("Sparse Matrix");
		}
		else {
			System.out.println("Not a Sparse Matrix");
		}

	}

}
