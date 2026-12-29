package MethodsPackage;

class mobile{
	private String brand;
	private String model;
	private double price;
	
	public void setBrand(String brand) {    //BRAND
		this.brand=brand;
	}
	public String getBrand() {
		return brand;
	}
	
	
	public void setModel(String model) {    // MODEL
		this.model=model;
	}
	public String getModel() {
		return model;
	}
	
	
	public void setPrice(double price) {   //PRICE		
		this.price=price;
	}
	public double getPrice() {
		return price;
	}
}

public class MobileGetterAndSetter {

	public static void main(String[] args) {
		
		mobile m=new mobile();
		m.setBrand("Vivo");
		m.setModel("latest");
		m.setPrice(40000);
		System.out.println("Brand:" + m.getBrand());
		System.out.println("Model:" + m.getModel());
		System.out.println("Price:" + m.getPrice());


	}

}
