package TaskPackage;

public class SortStringsAlphabetically {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="java programming";
		char a[] = s.toCharArray();
		
		for(int i = 0; i < a.length; i++) {
			for(int j = i + 1; j < a.length; j++) {
				if(a[i] > a[j]) {
					char temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}

		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]);
		}
	}

}
