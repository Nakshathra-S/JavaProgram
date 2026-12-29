package MethodsPackage;

class product{
	private int productid;
	private String productname;
	private int quantity;
	
	public void setdetails(int productid, String productname, int quantity) {
		this.productid=productid;
		this.productname=productname;
		this.quantity=quantity;
	}
	void display() {
		System.out.println("Product id: " + productid);
		System.out.println("Product name: " + productname);
		System.out.println("Quantity: " + quantity);
	}
}

public class ProductGetterAndSetter {

	public static void main(String[] args) {
		 
		product p=new product();
		p.setdetails(111,"cloths",1000);
		p.display();
		

	}

}
