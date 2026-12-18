package ArrayPackage;

public class MinimumOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {10,56,1,45,78};
		
		int min=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(min>arr[i]) {
				min=arr[i];
				
			}
			
		}
		System.out.println(min);
		
		
		

	}

}
