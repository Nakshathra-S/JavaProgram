package ArrayPackage;

public class AscendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {2,8,4,6,9,5};
		
		for(int i=0;i<arr.length;i++) {        //2
			for(int j=i+1;j<arr.length;j++) {   //8
				if(arr[i]>arr[j]) {            //2>8 8>4
					int temp = arr[j];        //temp=4
					arr[j]=arr[i];            //4--->8
					arr[i]=temp;	          //8---->4   2,4,8
				}
			}
		}
		for(int i=0;i<arr.length;i++) {
			
			System.out.print(arr[i] + " ");
		}

	}

}
