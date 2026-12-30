package InheritancePackage;

class Studentt{
	String name;
	int rollNo;
	Studentt(String name, int rollNo){
		this.name=name;
		this.rollNo=rollNo;
	}
	void displaystudent() {
		System.out.println("Name: " + name);
		System.out.println("Roll No: " + rollNo);
	}
}
class exam extends Studentt{
	int mark1;
	int mark2;
	int mark3;
	exam(String name, int rollNo,int mark1, int mark2, int mark3 ){
		super(name,rollNo);
		this.mark1=mark1;
		this.mark2=mark2;
		this.mark3=mark3;
	}
	void displayexam() {
		System.out.println("Marks1: " + mark1);
		System.out.println("Marks2: " + mark2);
		System.out.println("Marks3: " + mark3);
	}
}
class resultt extends exam{
	int total=0;
	double avg=0;
	 resultt(String name, int rollNo, int mark1, int mark2, int mark3) {
	        super(name, rollNo, mark1, mark2, mark3);
	    }

	 void calculatetotal() {
		total=mark1+mark2+mark3;
		System.out.println("Total marks: " + total);
	}
	 void average() {
		avg=total/3;
		System.out.println("Average:" + avg);
	}
	
}

public class MultiLevel_Exam {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		resultt r=new resultt("naks",101,35,85,91);
		
		r.displaystudent();
		r.displayexam();
		r.calculatetotal();
		r.average();
		

	}

}
