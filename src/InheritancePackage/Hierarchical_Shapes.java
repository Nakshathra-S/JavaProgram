package InheritancePackage;

class Shape {
    void display() {
        System.out.println("Area Calculation");
    }
}

class Circle extends Shape {
    double radius = 5;

    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
    }
}

class Rectangle extends Shape {
    int length = 10;
    int breadth = 5;

    void calculateArea() {
        int area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }
}

public class Hierarchical_Shapes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Circle c = new Circle();
	     Rectangle r = new Rectangle();

	     c.display();
	     c.calculateArea();

	     r.display();
	     r.calculateArea();

	}

}
