package ArrayPackage;

public class CheckingSortedOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {2,3,4,5,6,1};
		int count=0;
		int n = arr.length;
		
		for(int i=0;i<arr.length-1;i++) {        
			
				if(arr[i]<=arr[i+1]) { 
					count++;
				}
			
		}
		
		
		if(count==n-1) {
			System.out.println("Sorted Array");
		}
		else {
			System.out.println("Unsorted Array");
		}

	}

}
