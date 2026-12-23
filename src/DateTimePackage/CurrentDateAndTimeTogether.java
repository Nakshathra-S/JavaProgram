package DateTimePackage;
import java.time.*;
import java.time.format.*;


public class CurrentDateAndTimeTogether {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		LocalTime time = LocalTime.now();
		LocalDate date = LocalDate.now();
		
		DateTimeFormatter f1 = DateTimeFormatter.ofPattern("dd/MM/yyyy ");        // 12=MM dec=MMM december=MMMM
		DateTimeFormatter f2 = DateTimeFormatter.ofPattern("hh:mm:ss a"); 
		
		System.out.print(date.format(f1) + " " + time.format(f2));
		
		
		
		

	}

}
