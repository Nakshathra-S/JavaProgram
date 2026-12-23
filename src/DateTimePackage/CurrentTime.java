package DateTimePackage;
import java.time.*;
import java.time.format.*;

public class CurrentTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		LocalTime time = LocalTime.now();
		
		DateTimeFormatter f = DateTimeFormatter.ofPattern("hh:mm:ss a");        // 12=MM dec=MMM december=MMMM
		
		System.out.println(time.format(f));
		
		
		

	}

}
