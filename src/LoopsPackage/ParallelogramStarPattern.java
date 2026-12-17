package LoopsPackage;

public class ParallelogramStarPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for(int i=1; i<=6; i++) {
			for(int j=1; j<=i-1; j++) {
				System.out.print(" ");
			}
			for(int k=1; k<=6; k++) {
				System.out.print("* ");
			}
			
			System.out.println();
		}


	}

}
