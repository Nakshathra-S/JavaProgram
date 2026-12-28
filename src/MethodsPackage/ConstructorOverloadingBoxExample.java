package MethodsPackage;

class Box {
    int length;
    int breadth;
    int height;

    Box() {
        length = 1;
        breadth = 1;
        height = 1;
    }
    Box(int l) {
        length = l;
        breadth = l;
        height = l;
    }

    Box(int l, int b, int h) {
        length = l;
        breadth = b;
        height = h;
    }
    void calculateVolume() {
        int volume = length * breadth * height;
        System.out.println("Volume: " + volume);
    }
}

public class ConstructorOverloadingBoxExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Box b1 = new Box();
        Box b2 = new Box(5);
        Box b3 = new Box(10, 5, 2);

        b1.calculateVolume();
        b2.calculateVolume();
        b3.calculateVolume();

	}

}
