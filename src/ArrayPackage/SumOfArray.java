package ArrayPackage;

import java.util.Scanner;

public class SumOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		int arr[] = {10,20,30};
		int sum=0;

		for(int i=0;i< arr.length ;i++) {
			sum=sum+arr[i];
		}
		System.out.println(sum);
		
		
		

	}

}
