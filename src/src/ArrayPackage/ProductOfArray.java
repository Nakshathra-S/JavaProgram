package ArrayPackage;

public class ProductOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {1,2,3,4};
		int pro=1;
		
		for(int i=0;i<arr.length;i++) {
			pro=pro*arr[i];
		}
		System.out.println("product: " + pro);

	}

}
