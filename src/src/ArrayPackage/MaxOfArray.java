package ArrayPackage;
import java.util.*;

public class MaxOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

		int arr[] = new int[5];
		int max= arr[0]; 
		
		System.out.println("Enter 5 Numbers: ");
		
		for(int i=0; i< arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		for(int i=0;i< arr.length;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
			
		}
		System.out.println("Maximum Number: " +max);
		
	}

}
