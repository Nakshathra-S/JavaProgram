package ArrayPackage;

public class RemoveDuplicatesElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {1,2,3,1,4,5,4};
		
		
		int unique[] = new int[arr.length];
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<unique.length;j++) {
				if(arr[i] != unique[j]) {
					unique[j]=arr[i];
				}
			}
		}
		for(int i=0;i<unique.length;i++) {
			System.out.println(unique[i]);
		}
		
		


			
			
			
		

	}

}
