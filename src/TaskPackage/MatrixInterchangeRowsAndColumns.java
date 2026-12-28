package TaskPackage;

public class MatrixInterchangeRowsAndColumns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[][] = {{1,2,3},{4,5,6},{7,8,9}};

		for(int j=0; j<arr.length; j++) {
			int temp = arr[0][j];
			arr[0][j] = arr[2][j];
			arr[2][j] = temp;
		}

		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr.length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

	}

}
