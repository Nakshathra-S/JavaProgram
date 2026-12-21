package NumbersPackages;
import java.util.*;

public class SumofOddEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int even = 0;
        int odd = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                even = even + i;
            } else {
                odd = odd + i;
            }
        }

        System.out.println("Sum of Even = " + even);
        System.out.println("Sum of Odd = " + odd);

	}

}
