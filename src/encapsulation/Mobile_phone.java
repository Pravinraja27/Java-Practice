package encapsulation;

class Mobile{
	private String brand;
	private String model;
	private int price;
	
	public void setmobile(String brand,String model,int price) {
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	
	public String getBrand() {
		return brand;
	}
	public String getModel() {
		return model;
	}
	public int getPrice() {
		return price;
	}
}

public class Mobile_phone {

	public static void main(String[] args) {
		Mobile myphone=new Mobile();
		Mobile secphone=new Mobile();
		myphone.setmobile("Iphone", "18 pro max", 179000);
		secphone.setmobile("Samsung", "S26 ULTRA", 159000);
		System.out.println("Brand : "+myphone.getBrand());
		System.out.println("Model : "+myphone.getModel());
		System.out.println("Price : "+myphone.getPrice());
		System.out.println("Brand : "+secphone.getBrand());
		System.out.println("Model : "+secphone.getModel());
		System.out.println("Price : "+secphone.getPrice());
	}

}
