package ArrayPackage;
import java.util.*;

public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int arr[] = {4,5,7,3,9,1};
		int target = sc.nextInt();
		int index=-1;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) {
				index=i;
				break;
			
			}
		}
		 if (index != -1 ) {
	            System.out.println("fount at " + index);
	        }
	        else {
	            System.out.println("not found");
	        }
		
		
		
		
		
		
		

	}

}
