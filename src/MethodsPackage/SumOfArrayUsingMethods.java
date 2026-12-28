package MethodsPackage;

public class SumOfArrayUsingMethods {
	static int Sum(int[] arr) {
	    int sum = 0;

	    for (int i = 0; i < arr.length; i++) {
	        sum = sum + arr[i];
	    }
	    return sum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 int[] arr = {10, 20, 30, 40, 50};
		 int result = Sum(arr);

		 System.out.println("Sum: " + result);

	}

}
