package ArrayPackage;

public class TwoDArrayAddition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int A[][] = {{1,2},{3,4}};
		int B[][] = {{5,6},{7,8}};
		int C[][] = new int[2][2];
		
		for(int i=0;i<2;i++) {                 //Main Logic Of Addition
			for(int j=0;j<2;j++) {
				C[i][j] = A[i][j] + B[i][j];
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
		
		System.out.println("Sum of Array A and B");
		
		for(int i=0;i<2;i++) {                //Printing Sum of A and B
			for(int j=0;j<2;j++) {
				System.out.print(C[i][j] + " ");
			}
			System.out.println();
		}
		
		

	}

}
