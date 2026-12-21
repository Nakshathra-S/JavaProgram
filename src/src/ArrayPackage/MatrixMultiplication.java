package ArrayPackage;

public class MatrixMultiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int A[][] = {{1,2},{3,4}};
		int B[][] = {{5,6},{7,8}};
		int C[][] = new int[2][2];
		
		for(int i=0;i<2;i++) {                 //Main Logic Of multiplication
			for(int j=0;j<2;j++) {
				for(int k=0;k<2;k++) {
					C[i][j] += A[i][k] * B[k][j];
				}
			}
		}
		
		System.out.println("Array A");
		
		for(int i=0;i<2;i++) {                   //print Array A 
			for(int j=0;j<2;j++) {
				System.out.print(A[i][j] + " ");
			}
			System.out.println();
		}
		
		System.out.println("Array B");
		
		for(int i=0;i<2;i++) {               //print  ArrayB
			for(int j=0;j<2;j++) {
				System.out.print(B[i][j] + " ");
			}
			System.out.println();
		}
		
		System.out.println("Matrix Multiplicatio");
		
		for(int i=0;i<2;i++) {                //Printing product of A and B
			for(int j=0;j<2;j++) {
				System.out.print(C[i][j] + " ");
			}
			System.out.println();
		}
		

	}

}
