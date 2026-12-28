package TaskPackage;

public class IdentityMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[][] = {{1, 0, 0},{0, 1, 0},{0, 0, 1}};

	        boolean check = true;

	        for(int i = 0; i < arr.length; i++) {
	            for(int j = 0; j < arr[i].length; j++) {

	                if(i == j && arr[i][j] != 1) {
	                    check = false;
	                }
	                else if(i != j && arr[i][j] != 0) {
	                    check = false;
	                }
	            }
	        }

	        if(check)
	            System.out.println("Identity Matrix");
	        else
	            System.out.println("Not an Identity Matrix");

	}

}
