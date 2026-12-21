package ArrayPackage;
import java.util.*;

import java.util.Scanner;

public class SecondLargestNumberInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

		int arr[] = new int[5];
		int max= arr[0]; 
		int second = arr[0];
		
		System.out.println("Enter 5 Numbers: ");
		
		for(int i=0; i< arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				second=max;
				max=arr[i];
			}
			else if(arr[i] > second && arr[i] != max) {
				second=arr[i];
			}
		}
		System.out.println("Second largest: " + second);
	

	}

}
