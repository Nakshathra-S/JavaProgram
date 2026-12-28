package TaskPackage;

public class SortsMarksInAscendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int m[] = {98,23,59,66,87,78};
		
		for(int i=0;i<m.length;i++) {
			for(int j=i+1;j<m.length;j++) {
				if(m[i] > m[j]) {
					int temp=m[j];
					m[j] = m[i];
					m[i] = temp;
				}
			}
		}
		for(int i=0;i<m.length;i++) {
			System.out.print(m[i] + " ");
		}

	}

}
