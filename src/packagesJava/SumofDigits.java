package packagesJava;

public class SumofDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=1234;
		int sum=0;
		while(n>0) {
			int digit=n%10;
			sum=sum+digit;
			n=n/10;
		}
		System.out.println("sum of digits: " + sum);
		
		

	}

}
