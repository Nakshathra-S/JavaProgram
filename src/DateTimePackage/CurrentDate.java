package DateTimePackage;
import java.time.*;
import java.time.format.*;

public class CurrentDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LocalDate date = LocalDate.now();
		
		DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MMMM-yyyy");        // 12=MM dec=MMM december=MMMM
		
		System.out.println(date.format(f));
		
		
		
		
		
		
		
		
		
		

	}

}
