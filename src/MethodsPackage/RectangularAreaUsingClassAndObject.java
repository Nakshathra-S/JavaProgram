package MethodsPackage;

class Rectangle {
    int length;
    int breadth;

    Rectangle(int l, int b) {
        length = l;
        breadth = b;
    }
    void calculateArea() {
        int area = length * breadth;
        System.out.println("Area: " + area);
    }
    void calculatePerimeter() {
        int perimeter = 2 * (length + breadth);
        System.out.println("Perimeter: " + perimeter);
    }
}


public class RectangularAreaUsingClassAndObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Rectangle r1 = new Rectangle(10, 5);

        r1.calculateArea();
        r1.calculatePerimeter();

	}

}
