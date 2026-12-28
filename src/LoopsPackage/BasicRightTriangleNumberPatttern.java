package LoopsPackage;

public class BasicRightTriangleNumberPatttern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for(int i=10;i>=1;i--) {
			for(int j=i;j>=4-i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}

	}

}
