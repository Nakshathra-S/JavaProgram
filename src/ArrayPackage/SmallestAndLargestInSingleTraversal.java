package ArrayPackage;

public class SmallestAndLargestInSingleTraversal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {4,9,5,2,12};
		int max=arr[0];
		int min=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
			if(min>arr[i]) {
				min=arr[i];
			}
		}
		System.out.println("Max :" + max);
		System.out.println("Min: " + min);

	}

}
