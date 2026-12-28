package TaskPackage;

public class CheckForDiagonalMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[][] = {{1,0,0},{0,2,0},{0,0,3}};
		boolean check=true;
		
		for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                if(i != j && arr[i][j] != 0) {
                    check = false;
                    break;
                }
            }
        }

        if(check)
            System.out.println("Diagonal Matrix");
        else
            System.out.println("Not a Diagonal Matrix");


	}

}
