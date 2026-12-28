package LoopsPackage;

public class InternalVarsitySquarePaattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int rows=4;
		int col=3;
		
		for(int i=1;i<=rows;i++) {
			
			for(int j=1;j<=col;j++) {
				
				if(i==1 || i==4 || j==1 || j==3 ) {
					System.out.print("3");
				}
				else if(i==2) {
					System.out.print("1");
				}
				
				else if(i==3) {
					System.out.print("2");
				}
			}
			System.out.println();
		}

	}

}
