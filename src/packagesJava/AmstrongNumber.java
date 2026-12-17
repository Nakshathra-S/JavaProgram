package packagesJava;

public class AmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=153;
		int temp=n;
		int sum=0;
		while(n>0) {
			int digit = n%10;
			sum=sum+(int)Math.pow(digit, 3); 
			//sum=sum+digit*digit*digit;
			n=n/10;
		}
		System.out.println(temp);
		if(temp==sum) {
			System.out.println("Amstrong number");
		}
		else {
			System.out.println("Not a Amstrong number");
			
		}

	}

}
