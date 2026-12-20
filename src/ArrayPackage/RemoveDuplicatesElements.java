package ArrayPackage;

public class RemoveDuplicatesElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {10,20,10,30,20,40};
		
		
		//int unique[] = new int[arr.length];
		
		for(int i=0;i<arr.length;i++) {
			boolean duplicate=false;
			for(int j=0;j<i;j++) {
				if(arr[i]==arr[j]) {
					duplicate=true;
					break;
				}
			}
			if(duplicate==false) {
				System.out.print(arr[i] + " ");
			}
			
		}
		
		


			
			
			
		

	}

}
